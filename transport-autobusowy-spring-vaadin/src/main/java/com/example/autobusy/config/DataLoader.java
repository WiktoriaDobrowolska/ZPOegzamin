package com.example.autobusy.config;

import com.example.autobusy.model.KursAutobusu;
import com.example.autobusy.repository.KursAutobusuRepository;

import org.springframework.boot.*;
import org.springframework.stereotype.*;

@Component
public class DataLoader implements CommandLineRunner {
    private final KursAutobusuRepository r;

    public DataLoader(KursAutobusuRepository r) {
        this.r = r;
    }

    public void run(String... a) {
        if (r.count() == 0) {
            r.save(x("Warszawa — Kraków", 48, 75));
            r.save(x("Gdańsk — Toruń", 42, 55));
            r.save(x("Poznań — Wrocław", 50, 65));
        }
    }

    private KursAutobusu x(String n, int l, double cena) {
        KursAutobusu z = new KursAutobusu();
        z.setNazwa(n);
        z.setLiczbaDostepnych(l);
        z.setCenaJednostkowa(cena);
        z.setAktywny(true);
        return z;
    }
}
