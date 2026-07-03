package com.example.bank.config;

import com.example.bank.model.*;
import com.example.bank.repository.*;

import org.springframework.boot.*;
import org.springframework.stereotype.*;

@Component
public class DataLoader implements CommandLineRunner {
    private final KontoRepository r;

    public DataLoader(KontoRepository r) {
        this.r = r;
    }

    public void run(String... a) {
        if (r.count() == 0) {
            r.save(x("PL001", "klient", 5000));
            r.save(x("PL002", "klient", 1200));
            r.save(x("PL003", "admin", 10000));
        }
    }

    private Konto x(String n, String u, double s) {
        Konto k = new Konto();
        k.setNumer(n);
        k.setNazwaUzytkownika(u);
        k.setSaldo(s);
        k.setAktywne(true);
        return k;
    }
}
