package com.example.testingspring.Entities;

import jakarta.persistence.Embeddable;
import lombok.*;

@Embeddable
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CheckEmbeddable {
    private String fullname;
    private String email;
}
