package com.example.serwisrowerowy.config;

import com.example.serwisrowerowy.model.StanowiskoRowerowe;
import com.example.serwisrowerowy.repository.StanowiskoRoweroweRepository;

import org.springframework.boot.*;
import org.springframework.stereotype.*;

@Component
public class DataLoader implements CommandLineRunner {
    private final StanowiskoRoweroweRepository r;

    public DataLoader(StanowiskoRoweroweRepository r) {
        this.r = r;
    }

    public void run(String... a) {
        if (r.count() == 0) {
            r.save(x("Serwis podstawowy", 3, 60));
            r.save(x("Hamulce hydrauliczne", 1, 90));
            r.save(x("Centrowanie kół", 2, 75));
        }
    }

    private StanowiskoRowerowe x(String n, int l, double cena) {
        StanowiskoRowerowe z = new StanowiskoRowerowe();
        z.setNazwa(n);
        z.setLiczbaDostepnych(l);
        z.setCenaJednostkowa(cena);
        z.setAktywny(true);
        return z;
    }
}
