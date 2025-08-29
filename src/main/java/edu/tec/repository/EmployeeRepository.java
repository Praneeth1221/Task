package edu.tec.repository;


import edu.tec.entity.Attendance;
import edu.tec.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {


    @Query(value = "SELECT * FROM employees WHERE employee_id = :id", nativeQuery = true)
    Optional<Employee> findByIdNative(@Param("id") Long id);


    @Modifying
    @Transactional
    @Query(value = """
        UPDATE employees
        SET personal_phone = :personalPhone,
        personal_email = :personalEmail,
        permanent_address = :permanentAddress,
        current_address = :currentAddress,
        emergency_contact_name = :emergencyContactName,
        emergency_contact_number = :emergencyContactNumber,
        profile_picture_url = :profilePicture
        WHERE employee_id = :id
        """, nativeQuery = true)
    int updateEmployeeProfile(
        @Param("id") Long id,
        @Param("personalPhone") String personalPhone,
        @Param("personalEmail") String personalEmail,
        @Param("permanentAddress") String permanentAddress,
        @Param("currentAddress") String currentAddress,
        @Param("emergencyContactName") String emergencyContactName,
        @Param("emergencyContactNumber") String emergencyContactNumber,
        @Param("profilePicture") String profilePicture
    );


    @Query(value = "SELECT * FROM employees WHERE personal_email = :email", nativeQuery = true)
    Optional<Employee> findByPersonalEmail(@Param("email") String email);

}
