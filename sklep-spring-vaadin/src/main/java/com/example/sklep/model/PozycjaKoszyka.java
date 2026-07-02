package com.example.sklep.model;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

@Entity @Getter @Setter @NoArgsConstructor
public class PozycjaKoszyka {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private int ilosc;
    @ManyToOne private Produkt produkt;
    @JsonIgnore @ManyToOne private Koszyk koszyk;
}
