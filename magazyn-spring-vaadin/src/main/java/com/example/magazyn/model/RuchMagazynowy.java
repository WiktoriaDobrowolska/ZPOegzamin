package com.example.magazyn.model;

import jakarta.persistence.*;

import lombok.*;

import java.time.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class RuchMagazynowy {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nazwaUzytkownika;
    private String typ;
    private int ilosc;
    private double wartosc;
    private LocalDateTime data;
    private String status;

    @ManyToOne(optional = false)
    private Produkt produkt;
}
