package org.example.uberbookingservice.controllers;

import org.example.uberbookingservice.dtos.BookingRequestDto;
import org.example.uberbookingservice.dtos.BookingResponseDto;
import org.example.uberbookingservice.dtos.DriverLocationResponseDto;
import org.example.uberbookingservice.dtos.SearchDriverByradiusDto;
import org.example.uberbookingservice.service.BookingServiceImp;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;

import java.util.List;

@RestController
@RequestMapping("/api/v1/booking")
public class BookingController {

    private BookingServiceImp bookingServiceImp;
    private final RestClient restClient;
    private final String LOCATION_SERVICE="http://localhost:8084";

    public BookingController(BookingServiceImp bookingServiceImp, RestClient restClient){
        this.bookingServiceImp=bookingServiceImp;
        this.restClient = restClient;
    }

    @PostMapping()
    public ResponseEntity<BookingResponseDto> createNewBooking(@RequestBody BookingRequestDto bookingRequestDto){
        BookingResponseDto bookingResponseDto= bookingServiceImp.createBooking(bookingRequestDto);

        // Build the request payload expected by LocationService
        SearchDriverByradiusDto searchRequest = SearchDriverByradiusDto.builder()
                .latitude(bookingRequestDto.getStartLocation().getLatitude())
                .longitude(bookingRequestDto.getStartLocation().getLongitude())
                .build();

        List<DriverLocationResponseDto> drivers = restClient.post()
                .uri(LOCATION_SERVICE + "/api/location/nearby/drivers")
                .body(searchRequest)
                .retrieve()
                .body(new ParameterizedTypeReference<List<DriverLocationResponseDto>>() {});

        drivers.forEach(driverLocationResponseDto ->{
            System.out.println(driverLocationResponseDto.getDriverId()+ " " + "lat :"+ driverLocationResponseDto.getLatitude() +" "+ "long : "+ driverLocationResponseDto.getLongitude() );
        });

        return new ResponseEntity<>(bookingResponseDto, HttpStatus.OK);
    }
}
