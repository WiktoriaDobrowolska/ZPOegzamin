package com.example.szkola.model;

import jakarta.persistence.*;

import lombok.*;

import java.time.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class Ocena {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private double wartosc;
    private int waga;
    private String opis;
    private LocalDate data;

    @ManyToOne(optional = false)
    private Uczen uczen;

    @ManyToOne(optional = false)
    private Przedmiot przedmiot;
}
