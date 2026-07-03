package com.example.salon.config;

import com.example.salon.model.Fryzjer;
import com.example.salon.repository.FryzjerRepository;

import org.springframework.boot.*;
import org.springframework.stereotype.*;

@Component
public class DataLoader implements CommandLineRunner {
    private final FryzjerRepository r;

    public DataLoader(FryzjerRepository r) {
        this.r = r;
    }

    public void run(String... a) {
        if (r.count() == 0) {
            r.save(x("Ola — strzyżenie", 1, 90));
            r.save(x("Kasia — koloryzacja", 1, 130));
            r.save(x("Marek — barber", 1, 80));
        }
    }

    private Fryzjer x(String n, int l, double cena) {
        Fryzjer z = new Fryzjer();
        z.setNazwa(n);
        z.setLiczbaDostepnych(l);
        z.setCenaJednostkowa(cena);
        z.setAktywny(true);
        return z;
    }
}
