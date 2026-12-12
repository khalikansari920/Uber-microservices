package org.example.uberreviewservice.repository;

import org.example.uberreviewservice.models.Booking;
import org.example.uberreviewservice.models.Driver;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.config.JpaRepositoryConfigExtension;

import java.util.List;

public interface BookingRepository extends JpaRepository<Booking,Long> {
    //custom function to get all the booking of a driver by their ids
    List<Booking> findAllByDriverIn(List<Driver> drivers);
}
