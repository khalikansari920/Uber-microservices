package org.example.uberprojectlocationservice.service;

import org.example.uberprojectlocationservice.dtos.DriverLocationResponseDto;
import org.springframework.data.geo.*;
import org.springframework.data.redis.connection.RedisGeoCommands;
import org.springframework.data.redis.core.GeoOperations;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.data.redis.domain.geo.GeoReference;
import org.springframework.data.redis.domain.geo.Metrics;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class LocationServiceImp implements LocationService{
    private StringRedisTemplate stringRedisTemplate;

    private final String DRIVER_GEO_OPS_KEY="driver";
    private final Double SEARCH_RADIUS=5.0;

    public LocationServiceImp(StringRedisTemplate stringRedisTemplate){
        this.stringRedisTemplate=stringRedisTemplate;
    }
    @Override
    public boolean saveLocation(String driverId, Double longitude, Double latitude) {

        GeoOperations<String,String> geoOps= stringRedisTemplate.opsForGeo();
        geoOps.add(DRIVER_GEO_OPS_KEY ,
                new RedisGeoCommands.GeoLocation<>(driverId,
                        new Point(longitude, latitude)));

        return true;
    }

    @Override
    public List<DriverLocationResponseDto> getNEarbyDrivers(Double longitude, Double latitude) {

        GeoOperations<String,String> geoOps= stringRedisTemplate.opsForGeo();

        Distance radius=new Distance(SEARCH_RADIUS, Metrics.KILOMETERS);

        Circle circle= new Circle(new Point(longitude,latitude),radius);

        RedisGeoCommands.GeoRadiusCommandArgs args = RedisGeoCommands.GeoRadiusCommandArgs
                .newGeoRadiusArgs()
                .includeCoordinates();

//        GeoResults<RedisGeoCommands.GeoLocation<String>> results= geoOps.search(DRIVER_GEO_OPS_KEY,circle);

        GeoResults<RedisGeoCommands.GeoLocation<String>> results = geoOps.search(
                DRIVER_GEO_OPS_KEY,
                GeoReference.fromCoordinate(longitude, latitude),
                radius,
                args
        );

        List<DriverLocationResponseDto> drivers = new ArrayList<>();

        if (results != null) {
            for (GeoResult<RedisGeoCommands.GeoLocation<String>> driver : results) {
                Point point = driver.getContent().getPoint();
                if (point != null) {
                    DriverLocationResponseDto d = DriverLocationResponseDto.builder()
                            .driverId(driver.getContent().getName())
                            .longitude(point.getX())
                            .latitude(point.getY())
                            .build();
                    drivers.add(d);
                }
            }
        }
        return drivers;
    }
}
