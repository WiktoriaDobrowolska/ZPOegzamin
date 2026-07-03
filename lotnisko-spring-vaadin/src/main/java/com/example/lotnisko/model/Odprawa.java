package com.example.lotnisko.model;

import jakarta.persistence.*;

import lombok.*;

import java.util.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class Odprawa {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private boolean priorytet;
    private double oplata;
    private String status;

    @OneToOne(cascade = CascadeType.ALL)
    private Bilet bilet;

    @OneToMany(mappedBy = "odprawa", cascade = CascadeType.ALL)
    private List<Bagaz> bagaze = new ArrayList<>();
}
