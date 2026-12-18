package org.example.uberauthservice.dtos;

import lombok.*;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class AuthSigninDto {
    String email;
    String password;
}
