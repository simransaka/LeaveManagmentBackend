package com.employee.leaveManagement.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.employee.leaveManagement.Entity.Attendance;
import com.employee.leaveManagement.Exceptions.BadCredentialsException;
import com.employee.leaveManagement.Exceptions.NoDataFoundException;
import com.employee.leaveManagement.Model.AttendenceDTO;
import com.employee.leaveManagement.Model.GetDataDTO;
import com.employee.leaveManagement.Repository.AttendanceRepo;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AttendanceService {

    private final AttendanceRepo repo;

    // =========================================
    // ADD ATTENDANCE
    // =========================================

    public Attendance add(
            AttendenceDTO attendenceDTO) {

        // CAPTCHA VALIDATION
        if (attendenceDTO.getCaptchaVerified() == null
                || !attendenceDTO
                        .getCaptchaVerified()) {

            throw new BadCredentialsException(
                    "Captcha not verified");
        }

        LocalDateTime now =
                LocalDateTime.now();

        LocalDate today =
                now.toLocalDate();

        LocalTime currentTime =
                now.toLocalTime();

        String emailId =
                attendenceDTO.getEmailId();

        // FIND TODAY ATTENDANCE
        Optional<Attendance> attendance =
                repo.findByEmailIdAndDate(
                        emailId,
                        today);

        // =========================================
        // IF ATTENDANCE ALREADY EXISTS
        // =========================================

        if (attendance.isPresent()) {

            Attendance existingAttendance =
                    attendance.get();

            // SAVE MANAGER EVERY TIME
            existingAttendance.setManager(
                    attendenceDTO.getManager());

            // IN TIME
            if (existingAttendance
                    .getInTime() == null) {

                existingAttendance
                        .setInTime(currentTime);

                existingAttendance
                        .setInStatus(true);

            }

            // OUT TIME
            else if (existingAttendance
                    .getOutTime() == null) {

                existingAttendance
                        .setOutTime(currentTime);

                existingAttendance
                        .setInStatus(false);

            }

            return repo.save(
                    existingAttendance);
        }

        // =========================================
        // CREATE NEW ATTENDANCE
        // =========================================

        Attendance newAttendance =
                new Attendance();

        newAttendance.setEmailId(emailId);

        newAttendance.setDate(today);

        newAttendance.setInTime(currentTime);

        // SAVE MANAGER
        newAttendance.setManager(
                attendenceDTO.getManager());

        newAttendance.setInStatus(true);

        return repo.save(newAttendance);
    }

    // =========================================
    // GET ATTENDANCE BY EMAIL
    // =========================================

    public List<GetDataDTO> getAllByEmailId(
            String emailId) {

        List<Attendance> attendances =
                repo.findByEmailId(emailId);

        List<GetDataDTO> getDataDTOs =
                new ArrayList<>();

        if (attendances.isEmpty()) {

            throw new NoDataFoundException(
                    "No attendance record found for Employee with Email ID "
                            + emailId);
        }

        for (Attendance attendance :
                attendances) {

            GetDataDTO dto =
                    new GetDataDTO();

            dto.setEmailId(
                    attendance.getEmailId());

            dto.setDate(
                    attendance.getDate());

            dto.setInStatus(
                    attendance.getInStatus());

            dto.setInTime(
                    attendance.getInTime());

            dto.setOutTime(
                    attendance.getOutTime());

            dto.setManager(
                    attendance.getManager());

            getDataDTOs.add(dto);
        }

        return getDataDTOs;
    }

    // =========================================
    // GET ALL ATTENDANCE
    // =========================================

    public List<GetDataDTO> getAll() {

        List<Attendance> attendances =
                repo.findAll();

        List<GetDataDTO> getDataDTOs =
                new ArrayList<>();

        if (attendances.isEmpty()) {

            throw new NoDataFoundException(
                    "No attendance records found");
        }

        for (Attendance attendance :
                attendances) {

            GetDataDTO dto =
                    new GetDataDTO();

            dto.setEmailId(
                    attendance.getEmailId());

            dto.setDate(
                    attendance.getDate());

            dto.setInStatus(
                    attendance.getInStatus());

            dto.setInTime(
                    attendance.getInTime());

            dto.setOutTime(
                    attendance.getOutTime());

            dto.setManager(
                    attendance.getManager());

            getDataDTOs.add(dto);
        }

        return getDataDTOs;
    }

}