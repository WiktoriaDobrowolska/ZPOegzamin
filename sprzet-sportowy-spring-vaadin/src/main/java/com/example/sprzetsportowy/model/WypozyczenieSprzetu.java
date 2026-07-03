package com.example.sprzetsportowy.model;

import jakarta.persistence.*;

import lombok.*;

import java.time.LocalDate;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class WypozyczenieSprzetu {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nazwaUzytkownika;
    private LocalDate dataOd;
    private LocalDate dataDo;
    private int ilosc;
    private double koszt;
    private String status;

    @ManyToOne(optional = false)
    private SprzetSportowy sprzetSportowy;
}
