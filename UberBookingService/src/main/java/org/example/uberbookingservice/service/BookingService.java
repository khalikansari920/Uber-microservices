package org.example.uberbookingservice.service;

import org.example.uberbookingservice.dtos.BookingRequestDto;
import org.example.uberbookingservice.dtos.BookingResponseDto;

public interface BookingService {
    public BookingResponseDto createBooking(BookingRequestDto createBookingRequestDto);
}
