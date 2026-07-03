package com.example.kursy.config;

import com.example.kursy.model.KursJezykowy;
import com.example.kursy.repository.KursJezykowyRepository;

import org.springframework.boot.*;
import org.springframework.stereotype.*;

@Component
public class DataLoader implements CommandLineRunner {
    private final KursJezykowyRepository r;

    public DataLoader(KursJezykowyRepository r) {
        this.r = r;
    }

    public void run(String... a) {
        if (r.count() == 0) {
            r.save(x("Angielski A2", 12, 45));
            r.save(x("Niemiecki B1", 10, 50));
            r.save(x("Hiszpański A1", 14, 40));
        }
    }

    private KursJezykowy x(String n, int l, double cena) {
        KursJezykowy z = new KursJezykowy();
        z.setNazwa(n);
        z.setLiczbaDostepnych(l);
        z.setCenaJednostkowa(cena);
        z.setAktywny(true);
        return z;
    }
}
