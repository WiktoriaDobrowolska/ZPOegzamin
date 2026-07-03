package com.example.eventy.config;

import com.example.eventy.model.Wydarzenie;
import com.example.eventy.repository.WydarzenieRepository;

import org.springframework.boot.*;
import org.springframework.stereotype.*;

@Component
public class DataLoader implements CommandLineRunner {
    private final WydarzenieRepository r;

    public DataLoader(WydarzenieRepository r) {
        this.r = r;
    }

    public void run(String... a) {
        if (r.count() == 0) {
            r.save(x("Konferencja Java", 120, 90));
            r.save(x("Warsztaty Vaadin", 20, 45));
            r.save(x("Spotkanie IT", 60, 25));
        }
    }

    private Wydarzenie x(String n, int l, double cena) {
        Wydarzenie z = new Wydarzenie();
        z.setNazwa(n);
        z.setLiczbaDostepnych(l);
        z.setCenaJednostkowa(cena);
        z.setAktywny(true);
        return z;
    }
}
