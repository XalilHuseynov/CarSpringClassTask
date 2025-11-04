package com.example.springbootcarclasstask.service;

import com.example.springbootcarclasstask.dto.VehicleMaintenanceRequestDTO;
import com.example.springbootcarclasstask.dto.VehicleMaintenanceResponseDTO;
import com.example.springbootcarclasstask.enumeration.ServiceType;
import com.example.springbootcarclasstask.exception.custom.MaintenanceNotFoundException;
import com.example.springbootcarclasstask.mapper.VehicleMaintenanceMapper;
import com.example.springbootcarclasstask.model.VehicleMaintenance;
import com.example.springbootcarclasstask.repository.VehicleMaintenanceRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class VehicleMaintenanceService {

    public final VehicleMaintenanceRepository vehicleMaintenanceRepository;
    public final VehicleMaintenanceMapper vehicleMaintenanceMapper;

    public VehicleMaintenanceService(VehicleMaintenanceRepository vehicleMaintenanceRepository, VehicleMaintenanceMapper vehicleMaintenanceMapper) {
        this.vehicleMaintenanceRepository = vehicleMaintenanceRepository;
        this.vehicleMaintenanceMapper = vehicleMaintenanceMapper;
    }


    public List<VehicleMaintenanceResponseDTO> getAllMaintenances() {
        return vehicleMaintenanceRepository.findAll().stream()
                .map(vehicleMaintenanceMapper::toDto)
                .collect(Collectors.toList());
    }

    public VehicleMaintenanceResponseDTO getMaintenanceById(Long id) {
        VehicleMaintenance vehicleMaintenance = vehicleMaintenanceRepository.findById(id).orElseThrow(() -> new MaintenanceNotFoundException("Maintenance not found with ID : " + id));
        return vehicleMaintenanceMapper.toDto(vehicleMaintenance);
    }

    public void deleteMaintenance(Long id) {
        vehicleMaintenanceRepository.deleteById(id);
    }

    public VehicleMaintenanceResponseDTO createMaintenance(VehicleMaintenanceRequestDTO vehicleMaintenanceRequestDTO) {
        ServiceType serviceType = ServiceType.fromString(vehicleMaintenanceRequestDTO.getServiceType().toString());
        VehicleMaintenance newVehicle = vehicleMaintenanceMapper.toEntity(vehicleMaintenanceRequestDTO);
        vehicleMaintenanceRepository.save(newVehicle);
        return vehicleMaintenanceMapper.toDto(newVehicle);
    }

    public VehicleMaintenanceResponseDTO updateMaintenance(Long id, VehicleMaintenanceRequestDTO vehicleMaintenanceRequestDTO) {
        VehicleMaintenance existing = vehicleMaintenanceRepository.findById(id).orElseThrow(() -> new MaintenanceNotFoundException("Maintenance not found with ID : " + id));
        existing.setOwnerName(vehicleMaintenanceRequestDTO.getOwnerName());
        existing.setCost(vehicleMaintenanceRequestDTO.getCost());
        existing.setPlateNumber(vehicleMaintenanceRequestDTO.getPlateNumber());
        existing.setServiceDate(vehicleMaintenanceRequestDTO.getServiceDate());
        ServiceType serviceType = ServiceType.fromString(vehicleMaintenanceRequestDTO.getServiceType().toString());
        existing.setServiceType(serviceType);
        vehicleMaintenanceRepository.save(existing);
        return vehicleMaintenanceMapper.toDto(existing);
    }

}
