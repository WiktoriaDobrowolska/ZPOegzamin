package com.example.biblioteka.config;

import com.example.biblioteka.model.Ksiazka;
import com.example.biblioteka.repository.KsiazkaRepository;

import org.springframework.boot.*;
import org.springframework.stereotype.*;

@Component
public class DataLoader implements CommandLineRunner {
    private final KsiazkaRepository r;

    public DataLoader(KsiazkaRepository r) {
        this.r = r;
    }

    public void run(String... a) {
        if (r.count() == 0) {
            r.save(x("Lalka — Bolesław Prus", 3, 2));
            r.save(x("Wiedźmin — A. Sapkowski", 2, 3));
            r.save(x("Solaris — S. Lem", 4, 2.5));
        }
    }

    private Ksiazka x(String n, int l, double cena) {
        Ksiazka z = new Ksiazka();
        z.setNazwa(n);
        z.setLiczbaDostepnych(l);
        z.setCenaJednostkowa(cena);
        z.setAktywny(true);
        return z;
    }
}
