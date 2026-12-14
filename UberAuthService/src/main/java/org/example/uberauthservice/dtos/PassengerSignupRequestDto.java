package org.example.uberauthservice.dtos;

import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class PassengerSignupRequestDto {
    private String email;
    private String password;
    private String phoneNumber;
    private String name;
}
