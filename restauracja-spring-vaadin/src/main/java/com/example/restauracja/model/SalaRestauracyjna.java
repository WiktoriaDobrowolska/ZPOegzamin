package com.example.restauracja.model;
import com.fasterxml.jackson.annotation.JsonIgnore; import jakarta.persistence.*; import lombok.*;
import java.time.*; import java.util.*;
@Entity @Getter @Setter @NoArgsConstructor public class SalaRestauracyjna {
  @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id; private String nazwa; @OneToMany(mappedBy="sala") private List<Stolik> stoliki=new ArrayList<>();
}