package org.example.uberauthservice.controllers;

import org.example.uberauthservice.adapters.PassengerResponseDtopAdapterImp;
import org.example.uberauthservice.dtos.PassengerSignupRequestDto;
import org.example.uberauthservice.model.Passenger;
import org.example.uberauthservice.service.Authservice;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

    private Authservice authservice;
    private PassengerResponseDtopAdapterImp passengerResponseDtopAdapterImp;

    public AuthController(Authservice authservice,PassengerResponseDtopAdapterImp passengerResponseDtopAdapterImp){
        this.authservice=authservice;
        this.passengerResponseDtopAdapterImp=passengerResponseDtopAdapterImp;
    }
    @PostMapping("/signup/passengers")
    public ResponseEntity<?> singUp(@RequestBody PassengerSignupRequestDto request){
        Passenger newPassenger= authservice.signUpPassenger(request);
        if(newPassenger==null){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("email or phone number already exists");
        }
        return ResponseEntity.ok(passengerResponseDtopAdapterImp.convert(newPassenger));
    }
}
