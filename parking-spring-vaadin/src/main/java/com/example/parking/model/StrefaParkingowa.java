package com.example.parking.model;

import jakarta.persistence.*;

import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class StrefaParkingowa {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nazwa;
    private int liczbaDostepnych;
    private double cenaJednostkowa;
    private boolean aktywny = true;
}
