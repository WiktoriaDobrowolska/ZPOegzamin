package com.example.restauracja.model;
import com.fasterxml.jackson.annotation.JsonIgnore; import jakarta.persistence.*; import lombok.*;
import java.time.*; import java.util.*;
@Entity @Getter @Setter @NoArgsConstructor public class ZamowienieMenu {
  @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id; private String nazwa; private int ilosc; private double cena; @JsonIgnore @ManyToOne private RezerwacjaStolika rezerwacja;
}