package com.employee.leaveManagement.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.employee.leaveManagement.Entity.Report;
import java.util.List;


@Repository
public interface ReportRepo extends JpaRepository<Report, Integer>{
    
    Report findByEmployeeId(int employeeId);

}
