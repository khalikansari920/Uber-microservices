package org.example.uberbookingservice.dtos;

import lombok.*;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class DriverLocationResponseDto {
    String driverId;
    Double latitude;
    Double longitude;
}
