package com.example.lotnisko.model;

import jakarta.persistence.*;

import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class Bilet {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String numer;
    private String nazwaUzytkownika;
    private String imiePasazera;

    @Enumerated(EnumType.STRING)
    private TypBiletu typ;
}
