package com.example.podroze.config;

import com.example.podroze.model.Wycieczka;
import com.example.podroze.repository.WycieczkaRepository;

import org.springframework.boot.*;
import org.springframework.stereotype.*;

@Component
public class DataLoader implements CommandLineRunner {
    private final WycieczkaRepository r;

    public DataLoader(WycieczkaRepository r) {
        this.r = r;
    }

    public void run(String... a) {
        if (r.count() == 0) {
            r.save(x("Tatry", 20, 180));
            r.save(x("Mazury", 25, 150));
            r.save(x("Praga", 35, 240));
        }
    }

    private Wycieczka x(String n, int l, double cena) {
        Wycieczka z = new Wycieczka();
        z.setNazwa(n);
        z.setLiczbaDostepnych(l);
        z.setCenaJednostkowa(cena);
        z.setAktywny(true);
        return z;
    }
}
