package com.example.springbootcarclasstask.dto;

import com.example.springbootcarclasstask.enumeration.ServiceType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.Data;
import org.springframework.validation.annotation.Validated;

import java.time.LocalDate;

@Data
public class VehicleMaintenanceRequestDTO {

    @NotBlank(message = "Invalid plate number")
    private String plateNumber;

    @NotBlank(message = "Invalid owner name")
    private String ownerName;

    @Positive(message = "Price should be at least 0.01 usd")
    private double cost;

    private LocalDate serviceDate;

    @NotBlank(message = "Invalid service type(validation...)")
    private String serviceType;

}
