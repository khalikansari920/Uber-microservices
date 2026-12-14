package org.example.uberauthservice.service;

import org.example.uberauthservice.dtos.PassengerSignupRequestDto;
import org.example.uberauthservice.model.Driver;
import org.example.uberauthservice.model.Passenger;
import org.example.uberauthservice.repository.DriverRepository;
import org.example.uberauthservice.repository.PassengerRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.crypto.password4j.BcryptPassword4jPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class Authservice {

    private PassengerRepository passengerRepository;
    private DriverRepository driverRepository;
    private BCryptPasswordEncoder bCryptPasswordEncoder;

    public Authservice(PassengerRepository passengerRepository, DriverRepository driverRepository,
                       BCryptPasswordEncoder bCryptPasswordEncoder){
        this.passengerRepository=passengerRepository;
        this.driverRepository=driverRepository;
        this.bCryptPasswordEncoder=bCryptPasswordEncoder;
    }

    //before accepting a new singup , check if the email and phone number  is unique or not
    public Passenger signUpPassenger(PassengerSignupRequestDto passenger){
        Optional<Passenger> emailFound=passengerRepository.findByEmail(passenger.getEmail());
        Optional<Passenger> phoneNumberFound= passengerRepository.findByPhoneNumber(passenger.getPhoneNumber());

        //if any of those already exists then signing up should not be allowed
        if(!emailFound.isEmpty() || !phoneNumberFound.isEmpty()) return null;

        return passengerRepository.save(Passenger.builder()
                .email(passenger.getEmail())
                .name(passenger.getName())
                .password(bCryptPasswordEncoder.encode(passenger.getPassword()))
                .phoneNumber(passenger.getPhoneNumber())
                .build());
    }
}
