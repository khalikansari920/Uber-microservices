package org.example.uberreviewservice.repository;

import org.example.uberreviewservice.models.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.config.JpaRepositoryConfigExtension;

public interface BookingRepository extends JpaRepository<Booking,Long> {
}
