package edu.tec.model;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor

public class EmployeeDto {
    @NotBlank(message = "Personal phone number is required")
    @Pattern(regexp = "^[0-9]{10}$", message = "Phone number must be 10 digits")
    private String personalPhone;

    @Email(message = "Invalid email format")
    @NotBlank(message = "Personal email is required")
    private String personalEmail;

    @NotBlank(message = "Permanent address is required")
    private String permanentAddress;

    @NotBlank(message = "Current address is required")
    private String currentAddress;

    @NotBlank(message = "Emergency contact name is required")
    private String emergencyContactName;

    @NotBlank(message = "Emergency contact number is required")
    @Pattern(regexp = "^[0-9]{10}$", message = "Emergency contact number must be 10 digits")
    private String emergencyContactNumber;

    private String profilePicture;
}
