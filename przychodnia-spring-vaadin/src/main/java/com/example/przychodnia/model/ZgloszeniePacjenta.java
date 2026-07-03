package com.example.przychodnia.model;

import jakarta.persistence.*;

import lombok.*;

import java.time.*;
import java.util.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class ZgloszeniePacjenta {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String objawy;
    private boolean pilne;
    private LocalDateTime czasZgloszenia;
    private String status;
    @ManyToOne private Pacjent pacjent;
}
