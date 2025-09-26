package com.codewithsanto.mscustomers.domain.model;

import jakarta.persistence.*;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Customer {
    private String id;   // will be set after saving
    private String name;
    private String email;
}