package com.example.sklep.model;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.*;

import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class PozycjaZamowienia {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private int ilosc;
    private double cenaJednostkowa;
    @ManyToOne private Produkt produkt;
    @JsonIgnore @ManyToOne private Zamowienie zamowienie;
}
