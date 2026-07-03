package com.example.wizyty.config;

import com.example.wizyty.model.Lekarz;
import com.example.wizyty.repository.LekarzRepository;

import org.springframework.boot.*;
import org.springframework.stereotype.*;

@Component
public class DataLoader implements CommandLineRunner {
    private final LekarzRepository r;

    public DataLoader(LekarzRepository r) {
        this.r = r;
    }

    public void run(String... a) {
        if (r.count() == 0) {
            r.save(x("Anna Nowak — internista", 1, 180));
            r.save(x("Jan Kowalski — dermatolog", 1, 220));
            r.save(x("Maria Lis — ortopeda", 1, 250));
        }
    }

    private Lekarz x(String n, int l, double cena) {
        Lekarz z = new Lekarz();
        z.setNazwa(n);
        z.setLiczbaDostepnych(l);
        z.setCenaJednostkowa(cena);
        z.setAktywny(true);
        return z;
    }
}
