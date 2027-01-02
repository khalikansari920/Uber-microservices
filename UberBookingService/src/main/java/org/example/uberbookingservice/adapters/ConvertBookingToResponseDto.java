package org.example.uberbookingservice.adapters;

import org.example.uberbookingservice.dtos.BookingResponseDto;
import org.example.uberentityservice.models.Booking;

public interface ConvertBookingToResponseDto {
    public BookingResponseDto convertToResponse(Booking booking);
}
