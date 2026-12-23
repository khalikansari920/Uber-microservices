package org.example.uberauthservice.adapters;

import org.example.uberauthservice.dtos.PassengerResponseDto;
import org.example.uberentityservice.models.Passenger;
import org.springframework.stereotype.Component;

@Component
public class PassengerResponseDtopAdapterImp implements PassengerResponseDtoAdapter {
    @Override
    public PassengerResponseDto convert(Passenger p) {
        return PassengerResponseDto.builder()
                .name(p.getName())
                .email(p.getEmail())
                .phoneNumber(p.getPhoneNumber())
                .password(p.getPassword())
                .createdAt(p.getCreatedAt())
                .passengerId(p.getId())
                .build();
    }
}
