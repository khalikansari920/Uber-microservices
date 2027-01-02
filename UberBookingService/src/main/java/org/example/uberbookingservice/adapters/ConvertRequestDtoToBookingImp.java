package org.example.uberbookingservice.adapters;

import org.example.uberbookingservice.dtos.BookingRequestDto;
import org.example.uberbookingservice.repository.BookingRepository;
import org.example.uberbookingservice.repository.PassengerRepository;
import org.example.uberentityservice.models.Booking;
import org.example.uberentityservice.models.BookingStatus;
import org.example.uberentityservice.models.Passenger;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class ConvertRequestDtoToBookingImp implements ConvertRequestDtoToBooking {

    private final PassengerRepository passengerRepository;
    private final BookingRepository bookingRepository;

    public ConvertRequestDtoToBookingImp(PassengerRepository passengerRepository, BookingRepository bookingRepository) {
        this.passengerRepository = passengerRepository;
        this.bookingRepository=bookingRepository;
    }


    @Override
    public Booking convertToBooking(BookingRequestDto bookingRequestDto) {
        Optional<Passenger> passenger=passengerRepository.findById(bookingRequestDto.getPassengerId());

        return bookingRepository.save(Booking.builder()
                .bookStatus(BookingStatus.ASSIGNING_DRIVER)
                .passenger(passenger.get())
                .startLocation(bookingRequestDto.getStartLocation())
                .endLocation(bookingRequestDto.getEndLocation())
                .build());
    }
}
