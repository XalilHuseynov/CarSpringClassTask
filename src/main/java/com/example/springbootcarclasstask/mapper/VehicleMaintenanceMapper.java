package com.example.springbootcarclasstask.mapper;

import com.example.springbootcarclasstask.dto.VehicleMaintenanceRequestDTO;
import com.example.springbootcarclasstask.dto.VehicleMaintenanceResponseDTO;
import com.example.springbootcarclasstask.model.VehicleMaintenance;
import org.mapstruct.Mapper;


@Mapper(componentModel = "spring")
public interface VehicleMaintenanceMapper {

    VehicleMaintenance toEntity(VehicleMaintenanceRequestDTO vehicleMaintenanceRequestDTO);

    VehicleMaintenanceResponseDTO toDto(VehicleMaintenance vehicleMaintenance);
}
