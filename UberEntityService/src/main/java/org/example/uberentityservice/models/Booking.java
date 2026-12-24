package org.example.uberentityservice.models;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor

//to add indexes
//@Table(indexes = {
//        @Index(columnList = "driver_id")
//})
public class Booking extends BaseModel {

    @Enumerated(value = EnumType.STRING) //by default its ORDINAL
    private BookingStatus bookStatus;

    private LocalDateTime startTime;

    private LocalDateTime endTime;

    private Long totalDistance;

    @ManyToOne
    private Driver driver;

    @ManyToOne
    private Passenger passenger;

    @OneToOne
    private ExactLocation startLocation;

    @OneToOne
    private ExactLocation endLocation;

}
