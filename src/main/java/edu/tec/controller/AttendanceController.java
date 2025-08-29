package edu.tec.controller;

import edu.tec.model.CheckinDto;
import edu.tec.entity.Attendance;
import edu.tec.service.AttendanceService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/attendance")
@RequiredArgsConstructor
@CrossOrigin
public class AttendanceController {

    private final AttendanceService attendanceService;

    // Employee check-in
    @PostMapping("/checkin")
    public CheckinDto checkIn(@Valid @RequestBody CheckinDto dto) {
        return attendanceService.CheckIn(dto);
    }

    // 🔹 Get all attendance records for an employee
    @GetMapping("/{employeeId}")
    public List<Attendance> getAttendanceByEmployee(@PathVariable Long employeeId) {
        return attendanceService.getAttendanceByEmployee(employeeId);
    }
}
