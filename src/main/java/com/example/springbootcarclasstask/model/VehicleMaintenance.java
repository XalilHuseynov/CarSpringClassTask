package com.example.springbootcarclasstask.model;


import com.example.springbootcarclasstask.enumeration.ServiceType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@NoArgsConstructor
@AllArgsConstructor
@Entity
@Data
public class VehicleMaintenance {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String plateNumber;
    private String ownerName;
    private double cost;
    private LocalDate serviceDate;
    @Enumerated(EnumType.STRING)
    private ServiceType serviceType;

}
