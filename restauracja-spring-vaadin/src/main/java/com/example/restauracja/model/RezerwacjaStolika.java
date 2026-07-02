package com.example.restauracja.model;
import com.fasterxml.jackson.annotation.JsonIgnore; import jakarta.persistence.*; import lombok.*;
import java.time.*; import java.util.*;
@Entity @Getter @Setter @NoArgsConstructor public class RezerwacjaStolika {
  @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id; private String nazwaUzytkownika; private LocalDateTime dataOd; private LocalDateTime dataDo; private int liczbaOsob; private String status; @ManyToOne private Stolik stolik; @OneToMany(mappedBy="rezerwacja",cascade=CascadeType.ALL) private List<ZamowienieMenu> menu=new ArrayList<>();
}