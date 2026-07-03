package com.example.warsztat.config;

import com.example.warsztat.model.StanowiskoSerwisowe;
import com.example.warsztat.repository.StanowiskoSerwisoweRepository;

import org.springframework.boot.*;
import org.springframework.stereotype.*;

@Component
public class DataLoader implements CommandLineRunner {
    private final StanowiskoSerwisoweRepository r;

    public DataLoader(StanowiskoSerwisoweRepository r) {
        this.r = r;
    }

    public void run(String... a) {
        if (r.count() == 0) {
            r.save(x("Mechanika ogólna", 2, 120));
            r.save(x("Wulkanizacja", 2, 80));
            r.save(x("Diagnostyka komputerowa", 1, 150));
        }
    }

    private StanowiskoSerwisowe x(String n, int l, double cena) {
        StanowiskoSerwisowe z = new StanowiskoSerwisowe();
        z.setNazwa(n);
        z.setLiczbaDostepnych(l);
        z.setCenaJednostkowa(cena);
        z.setAktywny(true);
        return z;
    }
}
