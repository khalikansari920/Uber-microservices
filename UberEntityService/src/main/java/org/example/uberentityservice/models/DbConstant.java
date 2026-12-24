package org.example.uberentityservice.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import lombok.*;

@Entity
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class DbConstant extends BaseModel{

    @Column(nullable = false, unique = true)
    private String name;

    private String value;
}
