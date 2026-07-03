package com.example.akademik.config;

import com.example.akademik.model.Pokoj;
import com.example.akademik.repository.PokojRepository;

import org.springframework.boot.*;
import org.springframework.stereotype.*;

@Component
public class DataLoader implements CommandLineRunner {
    private final PokojRepository r;

    public DataLoader(PokojRepository r) {
        this.r = r;
    }

    public void run(String... a) {
        if (r.count() == 0) {
            r.save(x("Pokój 101", 2, 28));
            r.save(x("Pokój 202", 3, 24));
            r.save(x("Pokój 305", 1, 35));
        }
    }

    private Pokoj x(String n, int l, double cena) {
        Pokoj z = new Pokoj();
        z.setNazwa(n);
        z.setLiczbaDostepnych(l);
        z.setCenaJednostkowa(cena);
        z.setAktywny(true);
        return z;
    }
}
