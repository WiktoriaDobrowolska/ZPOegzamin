package com.example.catering.model;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class Dieta {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nazwa;
    private int kalorie;
    private double cenaZaDzien;
    private boolean wege;
    private boolean bezGlutenu;
    private boolean bezLaktozy;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name = "dieta_alergen",
            joinColumns = @JoinColumn(name = "dieta_id"),
            inverseJoinColumns = @JoinColumn(name = "alergen_id")
    )
    private Set<Alergen> alergeny = new HashSet<>();
}
