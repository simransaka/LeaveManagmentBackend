package com.employee.leaveManagement.Service;


import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.employee.leaveManagement.Entity.LeaveBalance;
import com.employee.leaveManagement.Entity.LeaveRequest;
import com.employee.leaveManagement.Exceptions.CouldNotSaveException;
import com.employee.leaveManagement.Exceptions.IdNotFoundException;
import com.employee.leaveManagement.Exceptions.NoDataFoundException;
import com.employee.leaveManagement.Model.LeaveRequestModel;
import com.employee.leaveManagement.Repository.LeaveBalanceRepo;
import com.employee.leaveManagement.Repository.LeaveRequestRepo;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class LeaveRequestService {

    
    @Autowired
    private LeaveRequestRepo repo;

    @Autowired
    private LeaveBalanceRepo leaveBalanceRepo;

    private final KafkaTemplate <String, LeaveRequestModel> kafkaTemplate;

    public void sendLeaveRequestMsg(LeaveRequestModel event){
        kafkaTemplate.send("Leave-Request-Topic-v2", event);
        System.out.println(event);
    }

    public List<LeaveRequestModel> getAll(){
        List<LeaveRequestModel> leaveRequestModels = new ArrayList<>();
        List<LeaveRequest> leaveRequests = repo.findAll();
        if(leaveRequests.isEmpty()){
            throw new NoDataFoundException("Leave Requests list is empty");
        }
        for(LeaveRequest leaveRequest : leaveRequests){
            LeaveRequestModel leaveRequestModel = new LeaveRequestModel();
            leaveRequestModel.setLeaveRequestId(leaveRequest.getLeaveRequestId());
            leaveRequestModel.setEmailId(leaveRequest.getEmailId());
            leaveRequestModel.setAppliedDate(leaveRequest.getAppliedDate());
            leaveRequestModel.setApprovedBy(leaveRequest.getApprovedBy());
            leaveRequestModel.setLeaveType(leaveRequest.getLeaveType());
            leaveRequestModel.setEndDate(leaveRequest.getEndDate());
            leaveRequestModel.setStartDate(leaveRequest.getStartDate());
            leaveRequestModel.setTotalDaysOfLeave(leaveRequest.getTotalDaysOfLeave());
            leaveRequestModel.setReason(leaveRequest.getReason());
            leaveRequestModel.setStatus(leaveRequest.getStatus());
            leaveRequestModel.setAdminEmailId(leaveRequest.getAdminEmailId());
            leaveRequestModels.add(leaveRequestModel);
        }
        return leaveRequestModels;
    }

    public List<LeaveRequestModel> getById(String emailId){
        List<LeaveRequestModel> leaveRequestModels = new ArrayList<>();
        List<LeaveRequest> leaveRequests = repo.findByEmailId(emailId);
        if(leaveRequests.isEmpty()){
        throw new IdNotFoundException("Leave requests with email id: " + emailId + " were not found");
        }
        for(LeaveRequest leaveRequest : leaveRequests){
            LeaveRequestModel leaveRequestModel = new LeaveRequestModel();
            leaveRequestModel.setLeaveRequestId(leaveRequest.getLeaveRequestId());
            leaveRequestModel.setEmailId(leaveRequest.getEmailId());
            leaveRequestModel.setAppliedDate(leaveRequest.getAppliedDate());
            leaveRequestModel.setApprovedBy(leaveRequest.getApprovedBy());
            leaveRequestModel.setLeaveType(leaveRequest.getLeaveType());
            leaveRequestModel.setEndDate(leaveRequest.getEndDate());
            leaveRequestModel.setStartDate(leaveRequest.getStartDate());
            leaveRequestModel.setTotalDaysOfLeave(leaveRequest.getTotalDaysOfLeave());
            leaveRequestModel.setReason(leaveRequest.getReason());
            leaveRequestModel.setStatus(leaveRequest.getStatus());
            leaveRequestModel.setAdminEmailId(leaveRequest.getAdminEmailId());
            leaveRequestModels.add(leaveRequestModel);
        }
        return leaveRequestModels;
    }

    public LeaveRequestModel add(LeaveRequestModel leaveRequestModel){
        try{
            LeaveRequest leaveRequest = new LeaveRequest();
            leaveRequest.setLeaveType(leaveRequestModel.getLeaveType());
            leaveRequest.setEmailId(leaveRequestModel.getEmailId());
            leaveRequest.setLeaveType(leaveRequestModel.getLeaveType());
            leaveRequest.setAppliedDate(new Date());
            leaveRequest.setApprovedBy("NA");
            leaveRequest.setEndDate(leaveRequestModel.getEndDate());
            leaveRequest.setReason(leaveRequestModel.getReason());
            leaveRequest.setStartDate(leaveRequestModel.getStartDate());
            leaveRequest.setTotalDaysOfLeave(leaveRequestModel.getTotalDaysOfLeave());
            leaveRequest.setStatus("pending");
            leaveRequest.setAdminEmailId(leaveRequestModel.getAdminEmailId());
            
            repo.save(leaveRequest);

            LeaveRequestModel newModel = new LeaveRequestModel();
            newModel.setLeaveRequestId(leaveRequest.getLeaveRequestId());
            newModel.setEmailId(leaveRequest.getEmailId());
            newModel.setTotalDaysOfLeave(leaveRequest.getTotalDaysOfLeave());
            newModel.setLeaveType(leaveRequest.getLeaveType());
            newModel.setStartDate(leaveRequest.getStartDate());
            newModel.setEndDate(leaveRequest.getEndDate());
            newModel.setAppliedDate(leaveRequest.getAppliedDate());
            newModel.setReason(leaveRequest.getReason());
            newModel.setStatus(leaveRequest.getStatus());
            newModel.setApprovedBy(leaveRequest.getApprovedBy());
            newModel.setAdminEmailId(leaveRequest.getAdminEmailId());
            sendLeaveRequestMsg(newModel);

            return newModel;
        }catch(Exception e){
            throw new CouldNotSaveException("Failed to save data - " + e.getMessage());
        }
    }

    public LeaveRequestModel update(int leaveRequestId, LeaveRequestModel leaveRequestModel){
        LeaveRequest leaveRequest = repo.findById(leaveRequestId)
        .orElseThrow(() -> new IdNotFoundException("Leave request Id " + leaveRequestId + " not found"));
        leaveRequest.setStatus(leaveRequestModel.getStatus());
        leaveRequest.setApprovedBy(leaveRequestModel.getApprovedBy());

        if("approved".equalsIgnoreCase(leaveRequest.getStatus())){
            LeaveBalance leaveBalance = leaveBalanceRepo.findByEmailId(leaveRequest.getEmailId());
            if(leaveBalance == null){
                throw new IdNotFoundException("Email Id " + leaveRequest.getEmailId() + " not found");
            }
           
            if("casual".equalsIgnoreCase(leaveRequest.getLeaveType())){
               
                int newUsedCasualLeaves = leaveBalance.getUsedCasualLeaves() + leaveRequest.getTotalDaysOfLeave();
                leaveBalance.setUsedCasualLeaves(newUsedCasualLeaves);
                int newRemainingCasualLeaves = leaveBalance.getRemainingCasualLeaves() - leaveRequest.getTotalDaysOfLeave();
                leaveBalance.setRemainingCasualLeaves(newRemainingCasualLeaves);
                
            }
            else if("sick".equalsIgnoreCase(leaveRequest.getLeaveType())){
                
                int newUsedSickLeaves = leaveBalance.getUsedSickLeaves() + leaveRequest.getTotalDaysOfLeave();
                leaveBalance.setUsedSickLeaves(newUsedSickLeaves);
                int newRemainingSickLeaves = leaveBalance.getRemainingSickLeaves() - leaveRequest.getTotalDaysOfLeave();
                leaveBalance.setRemainingSickLeaves(newRemainingSickLeaves);
            }
            else if("earned".equalsIgnoreCase(leaveRequest.getLeaveType())){
                
                int newUsedEarnedLeaves = leaveBalance.getUsedEarnedLeaves() + leaveRequest.getTotalDaysOfLeave();
                leaveBalance.setUsedEarnedLeaves(newUsedEarnedLeaves);
                int newRemainingEarnedLeaves = leaveBalance.getRemainingEarnedLeaves() - leaveRequest.getTotalDaysOfLeave();
                leaveBalance.setRemainingEarnedLeaves(newRemainingEarnedLeaves);
            }
            leaveBalanceRepo.save(leaveBalance);
        }

        repo.save(leaveRequest);

        LeaveRequestModel newModel = new LeaveRequestModel();
        newModel.setStatus(leaveRequest.getStatus());
        newModel.setApprovedBy(leaveRequest.getApprovedBy());
        newModel.setAdminEmailId(leaveRequest.getAdminEmailId());

        return newModel;
    }

}
