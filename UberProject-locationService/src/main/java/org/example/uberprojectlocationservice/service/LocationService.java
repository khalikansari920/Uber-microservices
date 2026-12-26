package org.example.uberprojectlocationservice.service;

import org.example.uberprojectlocationservice.dtos.DriverLocationResponseDto;

import java.util.List;

public interface LocationService {
    public boolean saveLocation(String driverId, Double longitude, Double latitude);

    public List<DriverLocationResponseDto> getNEarbyDrivers(Double longitude, Double latitude);
}
