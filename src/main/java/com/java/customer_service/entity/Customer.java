package com.java.customer_service.entity;

import com.java.customer_service.domain.Genre;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Customer {

    @Id
    private Integer id;

    @Column(name = "name")
    private String name;


    @Enumerated(EnumType.STRING)
    private Genre genre;
}
