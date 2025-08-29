package edu.tec.service;

import edu.tec.entity.Attendance;
import edu.tec.model.CheckinDto;

import java.util.List;

public interface AttendanceService {
    CheckinDto CheckIn(CheckinDto dto);
    List<Attendance> getAttendanceByEmployee(Long employeeId);
}
