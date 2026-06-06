package com.employee.leaveManagement.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.employee.leaveManagement.Entity.LeaveBalance;


@Repository
public interface LeaveBalanceRepo extends JpaRepository<LeaveBalance, Integer>{

    LeaveBalance findByEmailId(String emailId);

}
