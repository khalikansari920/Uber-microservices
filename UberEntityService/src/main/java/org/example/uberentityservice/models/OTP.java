package org.example.uberentityservice.models;

import jakarta.persistence.Entity;
import lombok.*;

import java.util.Random;

@Entity
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class OTP extends  BaseModel{
    private String code;

    private String sentToNumber;

    //to return a random otp to the phone number
    public static OTP generateOtp(String phoneNumber){
        Random random = new Random();

        //generating a 4 digit random number
        Integer code = random.nextInt(9000) + 1000;

        return OTP.builder().code(code.toString()).sentToNumber(phoneNumber).build();
    }
}
