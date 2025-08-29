package edu.tec.repository;
import edu.tec.entity.Attendance;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface AttendanceRepository extends JpaRepository<Attendance, Long> {
    @Query(value = "SELECT * FROM attendance WHERE employee_id = :employeeId AND date = :date", nativeQuery = true)
    Optional<Attendance> findTodayAttendance(@Param("employeeId") Long employeeId, @Param("date") LocalDate date);
    // 🔹 Get all attendance records for employee
    @Query(value = "SELECT * FROM attendance WHERE employee_id = :employeeId ORDER BY date DESC, time DESC", nativeQuery = true)
    List<Attendance> findAllByEmployeeId(@Param("employeeId") Long employeeId);
}

