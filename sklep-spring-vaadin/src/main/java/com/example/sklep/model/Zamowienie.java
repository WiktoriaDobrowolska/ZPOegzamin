package com.example.sklep.model;
import jakarta.persistence.*;
import lombok.*;
import java.util.*;

@Entity @Getter @Setter @NoArgsConstructor
public class Zamowienie {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nazwaUzytkownika;
    private double cenaKoncowa;
    private String status;
    @ManyToOne private KuponRabatowy kuponRabatowy;
    @OneToMany(mappedBy = "zamowienie", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<PozycjaZamowienia> pozycje = new ArrayList<>();
}
