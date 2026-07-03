package com.example.schronisko.model;

import jakarta.persistence.*;

import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class Zwierze {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String imie;
    private String gatunek;
    private String rozmiar;
    private int wiek;
    private boolean adoptowane;
}
