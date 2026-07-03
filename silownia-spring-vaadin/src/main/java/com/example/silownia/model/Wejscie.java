package com.example.silownia.model;

import jakarta.persistence.*;

import lombok.*;

import java.time.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class Wejscie {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDateTime czas;

    @ManyToOne(optional = false)
    private Karnet karnet;
}
