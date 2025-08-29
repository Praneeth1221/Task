package edu.tec.controller;

import edu.tec.model.CheckinDto;

import edu.tec.service.AttendanceService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/attendance")
@RequiredArgsConstructor
public class AttendanceController {
    @Autowired
    private final AttendanceService attendanceService;


    // Employee check-in
    @PostMapping("/checkin")
    public CheckinDto CheckIn(@Valid @RequestBody CheckinDto dto) {
        return attendanceService.CheckIn(dto);
    }
}
