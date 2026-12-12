package org.example.uberreviewservice.models;

import jakarta.persistence.Entity;
import jakarta.persistence.PrimaryKeyJoinColumn;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@PrimaryKeyJoinColumn(name="PassengerReviewId") // will give this table its own pk in join type
public class PassengerReview extends Review{
    private String PassengerReviewContent;

    private double rating;
}
