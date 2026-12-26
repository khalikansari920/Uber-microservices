package org.example.uberprojectlocationservice.controller;

import org.example.uberprojectlocationservice.dtos.DriverLocationResponseDto;
import org.example.uberprojectlocationservice.dtos.SaveDriverLocationRequestDto;
import org.example.uberprojectlocationservice.dtos.SearchDriverByradiusDto;
import org.example.uberprojectlocationservice.service.LocationServiceImp;
import org.springframework.data.geo.*;
import org.springframework.data.redis.connection.RedisGeoCommands;
import org.springframework.data.redis.core.GeoOperations;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.data.redis.domain.geo.Metrics;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/location")
public class LocationController {

    private LocationServiceImp locationServiceImp;

    public LocationController(LocationServiceImp locationServiceImp){
        this.locationServiceImp=locationServiceImp;
    }

    @PostMapping("/driver")
    public ResponseEntity<Boolean> saveDriverLocation(@RequestBody SaveDriverLocationRequestDto saveDriverLocationRequestDto){

        try {
            Boolean response=locationServiceImp.saveLocation(saveDriverLocationRequestDto.getDriverId(),saveDriverLocationRequestDto.getLongitude(),saveDriverLocationRequestDto.getLatitude());
            return new ResponseEntity<>(response , HttpStatus.OK);
        }
        catch(Exception e ){
            return new ResponseEntity<>(false, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

     @PostMapping("/nearby/drivers")
    public ResponseEntity<List<DriverLocationResponseDto>> getNearbyDrivers(@RequestBody SearchDriverByradiusDto searchDriverByradiusDto){
        try{
            List<DriverLocationResponseDto> availableDrivers= locationServiceImp.getNEarbyDrivers(searchDriverByradiusDto.getLongitude(),searchDriverByradiusDto.getLatitude());
            return new ResponseEntity<>(availableDrivers,HttpStatus.OK);
        }
        catch (Exception e){
            return new ResponseEntity<>(new ArrayList<>(),HttpStatus.NOT_FOUND);
        }
     }
}
