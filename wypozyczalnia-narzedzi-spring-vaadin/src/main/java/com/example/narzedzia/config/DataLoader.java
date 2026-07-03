package com.example.narzedzia.config;

import com.example.narzedzia.model.Narzedzie;
import com.example.narzedzia.repository.NarzedzieRepository;

import org.springframework.boot.*;
import org.springframework.stereotype.*;

@Component
public class DataLoader implements CommandLineRunner {
    private final NarzedzieRepository r;

    public DataLoader(NarzedzieRepository r) {
        this.r = r;
    }

    public void run(String... a) {
        if (r.count() == 0) {
            r.save(x("Wiertarka udarowa", 5, 35));
            r.save(x("Szlifierka kątowa", 4, 30));
            r.save(x("Myjka ciśnieniowa", 3, 55));
        }
    }

    private Narzedzie x(String n, int l, double cena) {
        Narzedzie z = new Narzedzie();
        z.setNazwa(n);
        z.setLiczbaDostepnych(l);
        z.setCenaJednostkowa(cena);
        z.setAktywny(true);
        return z;
    }
}
