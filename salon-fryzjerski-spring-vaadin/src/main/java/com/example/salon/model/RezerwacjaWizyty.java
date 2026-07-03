package com.example.salon.model;

import jakarta.persistence.*;

import lombok.*;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class RezerwacjaWizyty {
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
    private Fryzjer fryzjer;
}
