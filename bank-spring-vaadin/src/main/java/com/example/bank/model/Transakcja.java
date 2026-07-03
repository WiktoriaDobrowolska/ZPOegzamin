package com.example.bank.model;

import jakarta.persistence.*;

import lombok.*;

import java.time.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class Transakcja {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String typ;
    private double kwota;
    private double oplata;
    private LocalDateTime data;
    private String status;

    @ManyToOne(optional = false)
    private Konto konto;
}
