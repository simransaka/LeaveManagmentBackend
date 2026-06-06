package com.employee.leaveManagement.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.employee.leaveManagement.Entity.Employee;
import com.employee.leaveManagement.Entity.LeaveBalance;
import com.employee.leaveManagement.Entity.LeaveRequest;
import com.employee.leaveManagement.Entity.Users;
import com.employee.leaveManagement.Exceptions.CouldNotSaveException;
import com.employee.leaveManagement.Exceptions.IdNotFoundException;
import com.employee.leaveManagement.Exceptions.NoDataFoundException;
import com.employee.leaveManagement.Model.EmployeeModel;
import com.employee.leaveManagement.Model.LeaveBalanceModel;
import com.employee.leaveManagement.Model.UsersModel;
import com.employee.leaveManagement.Repository.UsersRepo;
import com.employee.leaveManagement.Repository.EmployeeRepo;
import com.employee.leaveManagement.Repository.LeaveBalanceRepo;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class EmployeeService{

    private final EmployeeRepo repo;
    private final UsersRepo usersRepo;
    private final LeaveBalanceRepo leaveBalanceRepo;
    private final PasswordEncoder passwordEncoder;

    public List<EmployeeModel> getAll(){
        List<EmployeeModel> employeeModels = new ArrayList<>();
        List<Employee> employees = repo.findAll();
        if(employees.isEmpty()){
            throw new NoDataFoundException("Employees list is empty");
        }
        for(Employee employee : employees){
            EmployeeModel employeeModel = new EmployeeModel();
            employeeModel.setEmployeeId(employee.getEmployeeId());
            employeeModel.setEmployeeName(employee.getEmployeeName());
            employeeModel.setDepartment(employee.getDepartment());
            employeeModel.setJobRole(employee.getJobRole());
            employeeModel.setEmailId(employee.getEmailId());
            employeeModel.setManager(employee.getManager());
            employeeModels.add(employeeModel);
        }
        return employeeModels;
    }

    public EmployeeModel getById(int employeeId){
        EmployeeModel newModel = new EmployeeModel();
        Employee employee = repo.findById(employeeId)
        .orElseThrow(() -> new IdNotFoundException("Employee with ID " + employeeId + " not found"));
        newModel.setEmployeeId(employee.getEmployeeId());
        newModel.setEmployeeName(employee.getEmployeeName());
        newModel.setDepartment(employee.getDepartment());
        newModel.setJobRole(employee.getJobRole());
        newModel.setEmailId(employee.getEmailId());
        newModel.setManager(employee.getManager());
        return newModel;
    }


    public EmployeeModel add(EmployeeModel employeeModel){
        try{
            Employee employee = new Employee();
            employee.setEmployeeName(employeeModel.getEmployeeName());
            employee.setDepartment(employeeModel.getDepartment());
            employee.setJobRole(employeeModel.getJobRole());
            employee.setEmailId(employeeModel.getEmailId());
            employee.setManager(employeeModel.getManager());

            repo.save(employee);

            EmployeeModel newModel = new EmployeeModel();
            newModel.setEmployeeId(employee.getEmployeeId());
            newModel.setEmployeeName(employee.getEmployeeName());
            newModel.setDepartment(employee.getDepartment());
            newModel.setJobRole(employee.getJobRole());
            newModel.setEmailId(employee.getEmailId());
            newModel.setManager(employee.getManager());

            LeaveBalance leaveBalance = new LeaveBalance();
            leaveBalance.setEmailId(employee.getEmailId());
            leaveBalance.setTotalCasualLeaves(6);
            leaveBalance.setTotalSickLeaves(6);
            leaveBalanceRepo.save(leaveBalance);

            return newModel;
        }catch(Exception e){
            throw new CouldNotSaveException("Failed to save data - " + e.getMessage());
        }
    }
}