package org.example.uberbookingservice.service;

import org.example.uberbookingservice.adapters.ConvertBookingToResponseDtoImp;
import org.example.uberbookingservice.adapters.ConvertRequestDtoToBookingImp;
import org.example.uberbookingservice.dtos.BookingRequestDto;
import org.example.uberbookingservice.dtos.BookingResponseDto;
import org.example.uberbookingservice.repository.BookingRepository;
import org.example.uberbookingservice.repository.PassengerRepository;
import org.example.uberentityservice.models.Booking;
import org.example.uberentityservice.models.BookingStatus;
import org.example.uberentityservice.models.Passenger;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class BookingServiceImp implements BookingService {

    private final ConvertRequestDtoToBookingImp convertRequestDtoToBookingImp;
    private final ConvertBookingToResponseDtoImp convertBookingToResponseDtoImp;

    public BookingServiceImp(ConvertRequestDtoToBookingImp convertRequestDtoToBookingImp, ConvertBookingToResponseDtoImp convertBookingToResponseDtoImp) {
        this.convertRequestDtoToBookingImp = convertRequestDtoToBookingImp;
        this.convertBookingToResponseDtoImp = convertBookingToResponseDtoImp;
    }


    @Override
    public BookingResponseDto createBooking(BookingRequestDto bookingRequestDto) {
        Booking booking = convertRequestDtoToBookingImp.convertToBooking(bookingRequestDto);
        return convertBookingToResponseDtoImp.convertToResponse(booking);
    }
}
