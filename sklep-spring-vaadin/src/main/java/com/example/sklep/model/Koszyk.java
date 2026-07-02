package com.example.sklep.model;
import jakarta.persistence.*;
import lombok.*;
import java.util.*;

@Entity @Getter @Setter @NoArgsConstructor
public class Koszyk {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nazwaUzytkownika;
    @OneToMany(mappedBy = "koszyk", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<PozycjaKoszyka> pozycje = new ArrayList<>();
}
