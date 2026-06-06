package com.employee.leaveManagement.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.employee.leaveManagement.Entity.LeaveRequest;


@Repository
public interface LeaveRequestRepo extends JpaRepository<LeaveRequest, Integer>{

    List<LeaveRequest> findByEmailId(String emailId);

} 
