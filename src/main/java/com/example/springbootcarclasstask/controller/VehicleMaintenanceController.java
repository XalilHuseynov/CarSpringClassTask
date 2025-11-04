package com.example.springbootcarclasstask.controller;


import com.example.springbootcarclasstask.dto.VehicleMaintenanceRequestDTO;
import com.example.springbootcarclasstask.dto.VehicleMaintenanceResponseDTO;
import com.example.springbootcarclasstask.service.VehicleMaintenanceService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/maintenances")
public class VehicleMaintenanceController {
    private final VehicleMaintenanceService vehicleMaintenanceService;

    public VehicleMaintenanceController(VehicleMaintenanceService vehicleMaintenanceService) {
        this.vehicleMaintenanceService = vehicleMaintenanceService;
    }

    @GetMapping
    public ResponseEntity<List<VehicleMaintenanceResponseDTO>> getAll() {
        return ResponseEntity.ok(vehicleMaintenanceService.getAllMaintenances());
    }

    @GetMapping("/{id}")
    public ResponseEntity<VehicleMaintenanceResponseDTO> getById(@PathVariable Long id) {
        return ResponseEntity.ok(vehicleMaintenanceService.getMaintenanceById(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        vehicleMaintenanceService.deleteMaintenance(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping
    public ResponseEntity<VehicleMaintenanceResponseDTO> create(@Valid @RequestBody VehicleMaintenanceRequestDTO vehicleMaintenanceRequestDTO){
        return ResponseEntity.status(HttpStatus.CREATED).body(vehicleMaintenanceService.createMaintenance(vehicleMaintenanceRequestDTO));
    }

    @PutMapping("/{id}")
    public ResponseEntity<VehicleMaintenanceResponseDTO> update(@PathVariable Long id, @Valid @RequestBody VehicleMaintenanceRequestDTO vehicleMaintenanceRequestDTO){
        return ResponseEntity.ok(vehicleMaintenanceService.updateMaintenance(id,vehicleMaintenanceRequestDTO));
    }

}
