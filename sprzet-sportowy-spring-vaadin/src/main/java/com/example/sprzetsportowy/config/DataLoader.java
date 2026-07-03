package com.example.sprzetsportowy.config;

import com.example.sprzetsportowy.model.SprzetSportowy;
import com.example.sprzetsportowy.repository.SprzetSportowyRepository;

import org.springframework.boot.*;
import org.springframework.stereotype.*;

@Component
public class DataLoader implements CommandLineRunner {
    private final SprzetSportowyRepository r;

    public DataLoader(SprzetSportowyRepository r) {
        this.r = r;
    }

    public void run(String... a) {
        if (r.count() == 0) {
            r.save(x("Narty zjazdowe", 8, 55));
            r.save(x("Rower górski", 5, 70));
            r.save(x("Deska SUP", 6, 45));
        }
    }

    private SprzetSportowy x(String n, int l, double cena) {
        SprzetSportowy z = new SprzetSportowy();
        z.setNazwa(n);
        z.setLiczbaDostepnych(l);
        z.setCenaJednostkowa(cena);
        z.setAktywny(true);
        return z;
    }
}
