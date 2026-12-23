package org.example.uberentityservice.models;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity //name property will name the object at java layer
@Table(name = "booking_review") // name of the db created will be booking_review

//@Inheritance(strategy = InheritanceType.SINGLE_TABLE) //used to create one single table with parent and all the childs
//@Inheritance(strategy = InheritanceType.TABLE_PER_CLASS ) // will create separate tables for both parent and child
//but child table will have all the properties from parent table as well (data redundancy)
@Inheritance(strategy = InheritanceType.JOINED) //will create separate table for both parent and child
//but child will not acquire properties from parent

public class Review extends BaseModel {
    //it is better to have booking id here because we need booking id to post a review
    //every review must belong to a booking
    @OneToOne
    @JoinColumn(nullable = false)
    private Booking booking;

    @Column(nullable = false) // this can't be null;
    private String content;

    @Column(nullable = false)
    private double rating;

}
