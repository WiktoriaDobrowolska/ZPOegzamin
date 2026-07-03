package com.example.magazyn.config;

import com.example.magazyn.model.Produkt;
import com.example.magazyn.repository.ProduktRepository;

import org.springframework.boot.*;
import org.springframework.stereotype.*;

@Component
public class DataLoader implements CommandLineRunner {
    private final ProduktRepository r;

    public DataLoader(ProduktRepository r) {
        this.r = r;
    }

    public void run(String... a) {
        if (r.count() == 0) {
            r.save(x("Laptop", 12, 3200));
            r.save(x("Monitor", 25, 900));
            r.save(x("Klawiatura", 40, 180));
        }
    }

    private Produkt x(String n, int stan, double cena) {
        Produkt p = new Produkt();
        p.setNazwa(n);
        p.setStan(stan);
        p.setCena(cena);
        p.setAktywny(true);
        return p;
    }
}
