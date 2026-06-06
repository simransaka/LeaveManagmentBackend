package com.employee.leaveManagement.Service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.employee.leaveManagement.Entity.Employee;
import com.employee.leaveManagement.Entity.LeaveBalance;
import com.employee.leaveManagement.Exceptions.CouldNotSaveException;
import com.employee.leaveManagement.Exceptions.IdNotFoundException;
import com.employee.leaveManagement.Exceptions.NoDataFoundException;
import com.employee.leaveManagement.Model.EmployeeModel;
import com.employee.leaveManagement.Model.LeaveBalanceModel;
import com.employee.leaveManagement.Repository.LeaveBalanceRepo;

@Service
public class LeaveBalanceService {

    @Autowired
    private LeaveBalanceRepo repo;

    public List<LeaveBalanceModel> getAll(){
        List<LeaveBalanceModel> leaveBalanceModels = new ArrayList<>();
        List<LeaveBalance> leaveBalances = repo.findAll();
        if(leaveBalances.isEmpty()){
            throw new NoDataFoundException("Leave Balances list is empty");
        }
        for(LeaveBalance leaveBalance : leaveBalances){
            LeaveBalanceModel leaveBalanceModel = new LeaveBalanceModel();
            leaveBalanceModel.setLeaveBalanceId(leaveBalance.getLeaveBalanceId());
            leaveBalanceModel.setEmailId(leaveBalance.getEmailId());
            leaveBalanceModel.setRemainingCasualLeaves(leaveBalance.getRemainingCasualLeaves());
            leaveBalanceModel.setTotalCasualLeaves(leaveBalance.getTotalCasualLeaves());
            leaveBalanceModel.setUsedCasualLeaves(leaveBalance.getUsedCasualLeaves());
            leaveBalanceModel.setTotalSickLeaves(leaveBalance.getTotalSickLeaves());
            leaveBalanceModel.setRemainingSickLeaves(leaveBalance.getRemainingSickLeaves());
            leaveBalanceModel.setUsedSickLeaves(leaveBalance.getUsedSickLeaves());
            leaveBalanceModels.add(leaveBalanceModel);
        }
        return leaveBalanceModels;
    }

    public LeaveBalanceModel getById(String emailId){
        LeaveBalanceModel leaveBalanceModel = new LeaveBalanceModel();
        LeaveBalance leaveBalance = repo.findByEmailId(emailId);
        if(leaveBalance == null){
        throw new IdNotFoundException("Leave balance with employee id: " + emailId + " was not found");
        }
        leaveBalanceModel.setLeaveBalanceId(leaveBalance.getLeaveBalanceId());
        leaveBalanceModel.setEmailId(emailId);
        leaveBalanceModel.setRemainingCasualLeaves(leaveBalance.getRemainingCasualLeaves());
        leaveBalanceModel.setTotalCasualLeaves(leaveBalance.getTotalCasualLeaves());
        leaveBalanceModel.setUsedCasualLeaves(leaveBalance.getUsedCasualLeaves());
        leaveBalanceModel.setTotalSickLeaves(leaveBalance.getTotalSickLeaves());
        leaveBalanceModel.setRemainingSickLeaves(leaveBalance.getRemainingSickLeaves());
        leaveBalanceModel.setUsedSickLeaves(leaveBalance.getUsedSickLeaves());
        leaveBalanceModel.setTotalEarnedLeaves(leaveBalance.getTotalEarnedLeaves());
        leaveBalanceModel.setRemainingEarnedLeaves(leaveBalance.getRemainingEarnedLeaves());
        leaveBalanceModel.setUsedEarnedLeaves(leaveBalance.getUsedEarnedLeaves());
        return leaveBalanceModel;
    }

    public LeaveBalanceModel add(LeaveBalanceModel leaveBalanceModel){
        try{
            LeaveBalance leaveBalance = repo.findByEmailId(leaveBalanceModel.getEmailId());

            if(leaveBalance == null){
                leaveBalance = new LeaveBalance();

                leaveBalance.setEmailId(leaveBalanceModel.getEmailId());

                leaveBalance.setTotalCasualLeaves(leaveBalanceModel.getTotalCasualLeaves());
                leaveBalance.setTotalSickLeaves(leaveBalanceModel.getTotalSickLeaves());

                leaveBalance.setRemainingCasualLeaves(leaveBalanceModel.getTotalCasualLeaves());
                leaveBalance.setRemainingSickLeaves(leaveBalanceModel.getTotalSickLeaves());

                leaveBalance.setUsedCasualLeaves(0);
                leaveBalance.setUsedSickLeaves(0);

                repo.save(leaveBalance);
            }
            else {
                throw new CouldNotSaveException("Leave balance already exists for employee");
            }

            LeaveBalanceModel newModel = new LeaveBalanceModel();
            newModel.setLeaveBalanceId(leaveBalance.getLeaveBalanceId());
            newModel.setEmailId(leaveBalance.getEmailId());
            newModel.setTotalCasualLeaves(leaveBalance.getTotalCasualLeaves());
            newModel.setTotalSickLeaves(leaveBalance.getTotalSickLeaves());
            newModel.setRemainingCasualLeaves(leaveBalance.getRemainingCasualLeaves());
            newModel.setRemainingSickLeaves(leaveBalance.getRemainingSickLeaves());
            newModel.setUsedCasualLeaves(leaveBalance.getUsedCasualLeaves());
            newModel.setUsedSickLeaves(leaveBalance.getUsedSickLeaves());

            return newModel;
        }catch(Exception e){
            throw new CouldNotSaveException("Failed to save data - " + e.getMessage());
        }
    }

}
