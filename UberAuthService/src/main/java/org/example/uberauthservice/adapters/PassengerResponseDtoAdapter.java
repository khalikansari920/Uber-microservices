package org.example.uberauthservice.adapters;

import org.example.uberauthservice.dtos.PassengerResponseDto;
import org.example.uberauthservice.model.Passenger;

public interface PassengerResponseDtoAdapter {
    public PassengerResponseDto convert(Passenger p);
}
