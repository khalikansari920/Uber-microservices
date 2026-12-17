package org.example.uberauthservice.service;

import org.example.uberauthservice.model.Passenger;
import org.example.uberauthservice.repository.PassengerRepository;
import org.example.uberauthservice.security.AuthPassengerDetails;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

import java.util.Optional;

//this class ias responsible for loading the user details in from of UserDetail class for auth

public class userDetailsServiceImp implements UserDetailsService {

    private PassengerRepository passengerRepository;

    public userDetailsServiceImp(PassengerRepository passengerRepository){
        this.passengerRepository=passengerRepository;
    }
    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        Optional<Passenger> found= passengerRepository.findPassengerByEmail(email);
        if(found.isPresent()){
            return new AuthPassengerDetails(found.get());
        }
        else {
            throw new UsernameNotFoundException("can not find passenger by given email");
        }
    }
}
