package com.employee.leaveManagement.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.employee.leaveManagement.Entity.TemporaryEmployeeData;
import java.util.List;
import java.util.Optional;


@Repository
public interface TemporaryEmployeeRepo extends JpaRepository<TemporaryEmployeeData, Integer>{

    Optional<TemporaryEmployeeData> findByEmailId(String emailId);

}
