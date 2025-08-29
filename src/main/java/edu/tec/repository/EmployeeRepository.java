package edu.tec.repository;


import edu.tec.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {


    @Query(value = "SELECT * FROM employees WHERE id = :id", nativeQuery = true)
    Optional<Employee> findByIdNative(@Param("id") Long id);


    @Query(value = """
            UPDATE employees
            SET personal_phone = :personalPhone,
                personal_email = :personalEmail,
                permanent_address = :permanentAddress,
                current_address = :currentAddress,
                emergency_contact_name = :emergencyContactName,
                emergency_contact_number = :emergencyContactNumber,
                profile_picture = :profilePicture
            WHERE id = :id
            """, nativeQuery = true)
    void updateEmployeeProfile(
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
