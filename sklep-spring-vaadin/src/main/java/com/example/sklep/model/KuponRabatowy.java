package com.example.sklep.model;
import jakarta.persistence.*;
import lombok.*;

@Entity @Getter @Setter @NoArgsConstructor
public class KuponRabatowy {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

private String kod;
private double procentRabatu;
private boolean aktywny;

}
