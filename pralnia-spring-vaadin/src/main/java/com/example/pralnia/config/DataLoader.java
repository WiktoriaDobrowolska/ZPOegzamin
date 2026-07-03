package com.example.pralnia.config;

import com.example.pralnia.model.UslugaPralnicza;
import com.example.pralnia.repository.UslugaPralniczaRepository;

import org.springframework.boot.*;
import org.springframework.stereotype.*;

@Component
public class DataLoader implements CommandLineRunner {
    private final UslugaPralniczaRepository r;

    public DataLoader(UslugaPralniczaRepository r) {
        this.r = r;
    }

    public void run(String... a) {
        if (r.count() == 0) {
            r.save(x("Pranie standardowe", 80, 12));
            r.save(x("Pranie delikatne", 30, 20));
            r.save(x("Pranie ekspresowe", 20, 28));
        }
    }

    private UslugaPralnicza x(String n, int l, double cena) {
        UslugaPralnicza z = new UslugaPralnicza();
        z.setNazwa(n);
        z.setLiczbaDostepnych(l);
        z.setCenaJednostkowa(cena);
        z.setAktywny(true);
        return z;
    }
}
