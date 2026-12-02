package org.example.uberreviewservice.models;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;

@EntityListeners(AuditingEntityListener.class)
@MappedSuperclass
@Getter
@Setter
public abstract class BaseModel {
    @Id //this annotation makes the id primary key of our table
    @GeneratedValue(strategy = GenerationType.IDENTITY) //auto increment
    protected long id;

    @Column(nullable = false)
//    @CreationTimestamp //used in hibernate(easier )
    @CreatedDate
    protected LocalDateTime CreatedAt;

//    @UpdateTimestam  //used in hibernate

    @LastModifiedDate
    @Column(nullable = false)
    protected LocalDateTime UpdatedAt;


}
