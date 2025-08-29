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
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // ----- Personal Details -----
    @NotBlank(message = "Full name is required")
    @Column(nullable = false)
    private String fullName;

    private String profilePicture;

    @NotBlank(message = "Personal phone number is required")
    @Pattern(regexp = "^[0-9]{10}$", message = "Phone number must be 10 digits")
    @Column(nullable = false)
    private String personalPhone;

    @Email(message = "Invalid email format")
    @NotBlank(message = "Personal email is required")
    @Column(nullable = false, unique = true)
    private String personalEmail;

    @NotBlank(message = "Emergency contact name is required")
    private String emergencyContactName;

    @NotBlank(message = "Emergency contact number is required")
    @Pattern(regexp = "^[0-9]{10}$", message = "Emergency contact number must be 10 digits")
    private String emergencyContactNumber;

    @NotBlank(message = "Permanent address is required")
    private String permanentAddress;

    @NotBlank(message = "Current address is required")
    private String currentAddress;

    @Email(message = "Invalid email format")
    @Column(nullable = false, unique = true)
    private String officialEmail;

    private String officialPhone; // optional

    @Column(nullable = false)
    private String designation;

    @Column(nullable = false)
    private String department;
}
