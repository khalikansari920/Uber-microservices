package org.example.uberreviewservice.models;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import org.hibernate.audit.spi.AuditEntityLoader;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity //name property will name the object at java layer
@Table(name = "bookingreview") // name of the db created will be bookingreview
@EntityListeners(AuditingEntityListener.class)
public class Review {
    @Id //this annotation makes the id primary key of our table
    @GeneratedValue(strategy = GenerationType.IDENTITY) //auto increment
    private long id;

    @Column(nullable = false) // this can't be null;
    private String content;

    @Column(nullable = false)
    private double rating;

    @Column(nullable = false)
//    @CreationTimestamp //used in hibernate(easier )
    @CreatedDate
    private LocalDateTime CreatedAt;

//    @UpdateTimestam  //used in hibernate

    @LastModifiedDate
    @Column(nullable = false)
    private LocalDateTime UpdatedAt;
}
