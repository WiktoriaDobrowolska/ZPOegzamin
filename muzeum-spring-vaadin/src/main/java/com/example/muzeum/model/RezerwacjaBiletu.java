package com.example.muzeum.model;

import jakarta.persistence.*;

import lombok.*;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class RezerwacjaBiletu {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nazwaUzytkownika;
    private LocalDateTime dataOd;
    private LocalDateTime dataDo;
    private int ilosc;
    private double koszt;
    private String status;

    @ManyToOne(optional = false)
    private Wystawa wystawa;
}
