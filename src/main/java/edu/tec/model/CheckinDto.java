package edu.tec.model;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CheckinDto {

    @NotNull(message = "Employee ID is required")
    private Long employeeId;

    @NotNull(message = "Latitude is required")
    private Double latitude;

    @NotNull(message = "Longitude is required")
    private Double longitude;

    // Response fields
    private String status;
    private String message;
    private String time;
    private String location;
}
