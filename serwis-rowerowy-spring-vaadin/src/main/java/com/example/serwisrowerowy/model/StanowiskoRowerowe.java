package com.example.serwisrowerowy.model;

import jakarta.persistence.*;

import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class StanowiskoRowerowe {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nazwa;
    private int liczbaDostepnych;
    private double cenaJednostkowa;
    private boolean aktywny = true;
}
