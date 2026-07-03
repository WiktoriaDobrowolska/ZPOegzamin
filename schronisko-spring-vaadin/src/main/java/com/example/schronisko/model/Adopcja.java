package com.example.schronisko.model;

import jakarta.persistence.*;

import lombok.*;

import java.time.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class Adopcja {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nazwaUzytkownika;
    private String preferowanyRozmiar;
    private int maksymalnyWiek;
    private int wynikDopasowania;
    private LocalDate data;
    private String status;

    @OneToOne(optional = false)
    private Zwierze zwierze;
}
