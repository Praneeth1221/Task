package edu.tec.service.impl;

import edu.tec.entity.Attendance;
import edu.tec.model.CheckinDto;
import edu.tec.repository.AttendanceRepository;
import edu.tec.service.AttendanceService;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

@Service
public class AttendanceServiceImpl implements AttendanceService {

    private final AttendanceRepository attendanceRepository;

    private static final double OFFICE_LAT = 6.9050;
    private static final double OFFICE_LNG = 79.8550;
    private static final double OFFICE_RADIUS_METERS = 500;

    public AttendanceServiceImpl(AttendanceRepository attendanceRepository) {
        this.attendanceRepository = attendanceRepository;
    }

    @Override
    public CheckinDto CheckIn(CheckinDto dto) {
        Optional<Attendance> todayAttendance = attendanceRepository.findTodayAttendance(dto.getEmployeeId(), LocalDate.now());
        if (todayAttendance.isPresent()) {
            dto.setStatus("Error");
            dto.setMessage("You have already checked in today.");
            return dto;
        }

        if (!isWithinGeoFence(dto.getLatitude(), dto.getLongitude())) {
            dto.setStatus("Error");
            dto.setMessage("You must be within office premises to check in.");
            return dto;
        }

        Attendance attendance = Attendance.builder()
                .employeeId(dto.getEmployeeId())
                .date(LocalDate.now())
                .time(LocalTime.now())
                .latitude(dto.getLatitude())
                .longitude(dto.getLongitude())
                .status("Checked-In")
                .build();

        attendanceRepository.save(attendance);

        dto.setStatus("Checked-In");
        dto.setMessage("Checked in at " + attendance.getTime() + " | Location Verified");
        dto.setTime(attendance.getTime().toString());
        dto.setLocation(attendance.getLatitude() + ", " + attendance.getLongitude());

        return dto;
    }

    @Override
    public List<Attendance> getAttendanceByEmployee(Long employeeId) {
        return attendanceRepository.findAllByEmployeeId(employeeId);
    }

    // 🔹 geo fence helpers
    private boolean isWithinGeoFence(double latitude, double longitude) {
        double distance = haversineDistance(latitude, longitude, OFFICE_LAT, OFFICE_LNG);
        return distance <= OFFICE_RADIUS_METERS;
    }

    private double haversineDistance(double lat1, double lon1, double lat2, double lon2) {
        final int EARTH_RADIUS = 6371000; // meters
        double dLat = Math.toRadians(lat2 - lat1);
        double dLon = Math.toRadians(lon2 - lon1);
        double a = Math.sin(dLat / 2) * Math.sin(dLat / 2)
                + Math.cos(Math.toRadians(lat1)) * Math.cos(Math.toRadians(lat2))
                * Math.sin(dLon / 2) * Math.sin(dLon / 2);
        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
        return EARTH_RADIUS * c;
    }
}
