package org.example.uberentityservice.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import lombok.*;
import org.hibernate.annotations.Fetch;
import org.hibernate.annotations.FetchMode;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Driver extends BaseModel {
    private String name;

    @Column(nullable = false, unique = true)
    private String licenseNumber;

    private String aadharCard;

    @Enumerated(value = EnumType.STRING)
    private DriverApprovalStatus driverApprovalStatus;

    @OneToOne(mappedBy = "driver", cascade = CascadeType.ALL)
    private Car car;

    // in the end driver will want the ride back to its home's closest location possible
    @OneToOne
    private ExactLocation home;

    private String activeCity;

    @OneToOne
    private ExactLocation lastKnownLocation;

    @DecimalMin(value = "0.00" , message = "rating must be greater than or equal to 0")
    @DecimalMax(value = "5.00" , message = "rating must be less than or equal to 5")
    private Double rating;

    private boolean isAvailable;

    private String phoneNumber;
    @OneToMany(mappedBy="driver", fetch = FetchType.LAZY)

    @Fetch(FetchMode.SUBSELECT)
    private List<Booking> driverBookings= new ArrayList<>();
}
