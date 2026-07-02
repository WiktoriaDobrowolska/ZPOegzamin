package com.example.catering.model;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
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
public class KlientProfilZywieniowy {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nazwaUzytkownika;
    private int wymaganeKalorie;
    private boolean wege;
    private boolean bezGlutenu;
    private boolean bezLaktozy;

    @ManyToMany(fetch = FetchType.EAGER)
    private Set<Alergen> wykluczoneAlergeny = new HashSet<>();
}
