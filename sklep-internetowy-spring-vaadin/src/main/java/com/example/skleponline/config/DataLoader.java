package com.example.skleponline.config;

import com.example.skleponline.model.Produkt;
import com.example.skleponline.repository.ProduktRepository;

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
            r.save(x("Słuchawki", 15, 250));
            r.save(x("Mysz", 30, 120));
            r.save(x("Kamera", 8, 450));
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
