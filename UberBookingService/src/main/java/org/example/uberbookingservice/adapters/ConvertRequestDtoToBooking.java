package org.example.uberbookingservice.adapters;

import org.example.uberbookingservice.dtos.BookingRequestDto;
import org.example.uberentityservice.models.Booking;

public interface ConvertRequestDtoToBooking {
    public Booking convertToBooking(BookingRequestDto createBookingRequestDto);
}
