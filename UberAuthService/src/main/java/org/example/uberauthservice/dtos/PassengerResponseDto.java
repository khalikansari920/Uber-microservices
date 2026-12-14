package org.example.uberauthservice.dtos;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class PassengerResponseDto {
    private long passengerId;
    private String email;
    private String phoneNumber;
    private String password; // this will be encrypted
    private String name;
    private LocalDateTime createdAt;
}
