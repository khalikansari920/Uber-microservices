package org.example.uberauthservice.controllers;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.example.uberauthservice.adapters.PassengerResponseDtopAdapterImp;
import org.example.uberauthservice.dtos.AuthSigninDto;
import org.example.uberauthservice.dtos.PassengerSignupRequestDto;
import org.example.uberauthservice.service.Authservice;
import org.example.uberauthservice.service.JwtService;
import org.example.uberentityservice.models.Passenger;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {
    @Value("${cookie.expiry}")
    private int cookieExpiry;

    private Authservice authservice;
    private PassengerResponseDtopAdapterImp passengerResponseDtopAdapterImp;
    private AuthenticationManager authenticationManager;
    private JwtService jwtService;

    public AuthController(Authservice authservice,
                          PassengerResponseDtopAdapterImp passengerResponseDtopAdapterImp,
                          AuthenticationManager authenticationManager ,
                          JwtService jwtService){
        this.authservice=authservice;
        this.passengerResponseDtopAdapterImp=passengerResponseDtopAdapterImp;
        this.authenticationManager=authenticationManager;
        this.jwtService=jwtService;
    }

    @PostMapping("/signup/passenger")
    public ResponseEntity<?> singUp(@RequestBody PassengerSignupRequestDto request){
        System.out.println("inside the signup");
        Passenger newPassenger= authservice.signUpPassenger(request);
        if(newPassenger==null){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("email or phone number already exists");
        }
        return ResponseEntity.ok(passengerResponseDtopAdapterImp.convert(newPassenger));
    }

    @PostMapping("/signin/passenger")
    public ResponseEntity<?> signin(@RequestBody AuthSigninDto authSigninDto, HttpServletResponse response){

        Authentication authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(authSigninDto.getEmail(), authSigninDto.getPassword()));
        if(authentication.isAuthenticated()){
            String jwtToken = jwtService.createToken(authSigninDto.getEmail());
            ResponseCookie cookie= ResponseCookie.from("JwtToken", jwtToken)
                    .httpOnly(true)
                    .secure(false)
                    .maxAge(cookieExpiry)
                    .path("/")
                    .build();

            response.setHeader(HttpHeaders.SET_COOKIE, cookie.toString());
            return new ResponseEntity<>(HttpStatus.OK);
        }
        else {
            return new ResponseEntity<>("user not found ", HttpStatus.BAD_REQUEST);
        }
    }

    @PostMapping("/validate")
    public ResponseEntity<?> validate(HttpServletRequest request){
        System.out.println("inside validate controller");
        return new ResponseEntity<>("success", HttpStatus.OK);
    }
}
