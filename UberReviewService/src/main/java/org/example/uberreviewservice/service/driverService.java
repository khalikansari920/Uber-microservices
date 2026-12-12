package org.example.uberreviewservice.service;

import jakarta.transaction.Transactional;
import org.example.uberreviewservice.models.Booking;
import org.example.uberreviewservice.models.Driver;
import org.example.uberreviewservice.repository.BookingRepository;
import org.example.uberreviewservice.repository.DriverRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class driverService implements CommandLineRunner {

    private DriverRepository driverRepository;
    private BookingRepository bookingRepository;

    driverService(DriverRepository driverRepository, BookingRepository bookingRepository){
        this.driverRepository=driverRepository;
        this.bookingRepository=bookingRepository;
    }

    @Transactional
    @Override
    public void run(String... args) throws Exception {
//        Driver d= driverRepository.rawFindByIdAndLicence(1,"12345");
//        if (d!=null) System.out.println(d.getCreatedAt() + "  "+ d.getName());
//
//        Driver d2=driverRepository.hqlRawFindByIdAndLicence(2,"54321");
//        if(d2!=null) System.out.println(d2.getCreatedAt() + "  "+ d2.getName());

        //custom defining list to mimic the N+1 problem
        List<Long> driverIds = new ArrayList<>(List.of(1L,2L,3L));

        //ways to handle N+1 problem - 1st is custom handling
        List<Driver> drivers= driverRepository.findAllByIdIn(driverIds);
//        List<Booking> bookingsOfDriver= bookingRepository.findAllByDriverIn(drivers);
//        System.out.println(bookingsOfDriver.get(3).getId());

        //2nd way to handle is by for loop but mention fetchTpe to be SUBSELECT IN driver above booking
        //instead of running the for loop, spring only gives a single batch query to sql
        //this is provided to us by spring itself

        for(Driver d:drivers){
            List<Booking> b= d.getDriverBookings();
            b.forEach(booking -> System.out.println(booking.getId()));
        }
    }
}
