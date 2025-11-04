package com.example.springbootcarclasstask.dto;

import com.example.springbootcarclasstask.enumeration.ServiceType;
import lombok.Data;

import java.time.LocalDate;

@Data
public class VehicleMaintenanceResponseDTO {

    private Long id;
    private String plateNumber;
    private String ownerName;
    private double cost;
    private LocalDate serviceDate;
    private ServiceType serviceType;


}
