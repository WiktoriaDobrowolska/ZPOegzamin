package com.example.silownia.model;

import jakarta.persistence.*;

import lombok.*;

import java.time.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class Karnet {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String typ;
    private LocalDate dataOd;
    private LocalDate dataDo;
    private int limitWejsc;
    private int wykorzystaneWejscia;
    private double cena;
    private String status;

    @ManyToOne(optional = false)
    private KlientSilowni klient;
}
