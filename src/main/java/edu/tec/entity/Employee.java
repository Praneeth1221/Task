package edu.tec.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.*;

@Entity
@Table(name = "employees")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Employee {

    @Id
    @Column(name = "employee_id")
    private Long id;

    // ----- Personal Details -----
    @Column(name = "full_name", nullable = false)
    private String fullName;

    @Column(name = "profile_picture_url")
    private String profilePicture;

    @Column(name = "personal_phone", nullable = false)
    private String personalPhone;

    @Column(name = "personal_email", nullable = false, unique = true)
    private String personalEmail;

    @Column(name = "emergency_contact_name")
    private String emergencyContactName;

    @Column(name = "emergency_contact_number")
    private String emergencyContactNumber;

    @Column(name = "permanent_address")
    private String permanentAddress;

    @Column(name = "current_address")
    private String currentAddress;

    @Column(name = "official_email", nullable = false, unique = true)
    private String officialEmail;

    @Column(name = "official_phone")
    private String officialPhone; // optional

    @Column(name = "designation", nullable = false)
    private String designation;

    @Column(name = "department", nullable = false)
    private String department;
}
