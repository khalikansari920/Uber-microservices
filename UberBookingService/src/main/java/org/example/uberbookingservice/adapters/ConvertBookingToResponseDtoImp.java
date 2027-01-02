package org.example.uberbookingservice.adapters;

import org.example.uberbookingservice.dtos.BookingResponseDto;
import org.example.uberentityservice.models.Booking;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class ConvertBookingToResponseDtoImp implements ConvertBookingToResponseDto{

    @Override
    public BookingResponseDto convertToResponse(Booking booking) {
        BookingResponseDto responseDto= BookingResponseDto.builder()
                .bookingId(booking.getId())
                .bookingStatus(booking.getBookStatus())
                .build();

        return responseDto;
    }
}
