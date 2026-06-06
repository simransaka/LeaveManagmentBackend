package com.employee.leaveManagement.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.employee.leaveManagement.Entity.Employee;
import com.employee.leaveManagement.Entity.Users;

import java.util.List;
import java.util.Optional;


@Repository
public interface EmployeeRepo extends JpaRepository<Employee, Integer>{

    Optional<Employee> findByEmailId(String emailId);

}
