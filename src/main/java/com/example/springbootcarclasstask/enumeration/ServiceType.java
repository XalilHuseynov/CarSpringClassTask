package com.example.springbootcarclasstask.enumeration;

import com.example.springbootcarclasstask.exception.custom.InvalidServiceTypeException;

import java.util.Arrays;

public enum ServiceType {
    OIL_CHANGE,
    BRAKE_CHECK,
    ENGINE_DIAGNOSIS,
    TIRE_REPLACEMENT,
    GENERAL_INSPECTION;


    //requestDto-da gələn serviceType (value olaraq bura ötürəcik) burada yoxlanır.
    public static ServiceType fromString(String value){
        return Arrays.stream(ServiceType.values())
                .filter(type->type.name().equalsIgnoreCase(value))
                .findFirst().orElseThrow(()->new InvalidServiceTypeException("invalid service type : "+value));
    }

}
