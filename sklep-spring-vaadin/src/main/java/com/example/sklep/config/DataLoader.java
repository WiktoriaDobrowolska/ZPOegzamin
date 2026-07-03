package com.example.sklep.config;

import com.example.sklep.model.Produkt;
import com.example.sklep.repository.ProduktRepository;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DataLoader implements CommandLineRunner {
    private final ProduktRepository produkty;

    public DataLoader(ProduktRepository produkty) {
        this.produkty = produkty;
    }

    @Override
    public void run(String... args) {
        if (produkty.count() == 0) {
            produkty.saveAll(
                    List.of(
                            produkt("Słuchawki", 199, 12),
                            produkt("Klawiatura", 329, 8),
                            produkt("Mysz", 129, 20)));
        }
    }

    private Produkt produkt(String nazwa, double cena, int stan) {
        Produkt produkt = new Produkt();
        produkt.setNazwa(nazwa);
        produkt.setCena(cena);
        produkt.setStanMagazynowy(stan);
        return produkt;
    }
}
