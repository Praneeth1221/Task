package edu.tec.service;

import edu.tec.entity.Attendance;
import edu.tec.model.CheckinDto;

public interface AttendanceService {
    CheckinDto CheckIn(CheckinDto dto);
}
