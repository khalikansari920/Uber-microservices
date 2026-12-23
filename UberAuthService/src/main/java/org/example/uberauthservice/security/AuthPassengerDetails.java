package org.example.uberauthservice.security;

import org.example.uberentityservice.models.Passenger;
import org.jspecify.annotations.Nullable;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;

//why we need this class?
//because spring security works on UserDetails polymorphic type for auth

public class AuthPassengerDetails implements UserDetails {

    private String username; //this is email in our case \

    private String password;


    public AuthPassengerDetails (Passenger passenger){
        this.password=passenger.getPassword();
        this.username=passenger.getEmail() ;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of();
    }

    @Override
    public @Nullable String getPassword() {
        return this.password;
    }

    @Override
    public String getUsername() {
        return this.username;
    }
}
