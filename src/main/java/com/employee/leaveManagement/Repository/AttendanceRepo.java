package com.employee.leaveManagement.Repository;

import org.hibernate.id.IntegralDataTypeHolder;
import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.stereotype.Repository;
import com.employee.leaveManagement.Entity.Attendance;

import java.time.LocalDate;
import java.util.Date;
import java.util.List;
import java.util.Optional;


@Repository
public interface AttendanceRepo extends JpaRepository<Attendance, Integer>{

    Optional<Attendance> findByEmailIdAndDate(String emailId, LocalDate date);

    List<Attendance> findByEmailId(String emailId);

}
