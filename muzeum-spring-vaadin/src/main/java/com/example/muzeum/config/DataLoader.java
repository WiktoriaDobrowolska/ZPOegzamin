package com.example.muzeum.config;

import com.example.muzeum.model.Wystawa;
import com.example.muzeum.repository.WystawaRepository;

import org.springframework.boot.*;
import org.springframework.stereotype.*;

@Component
public class DataLoader implements CommandLineRunner {
    private final WystawaRepository r;

    public DataLoader(WystawaRepository r) {
        this.r = r;
    }

    public void run(String... a) {
        if (r.count() == 0) {
            r.save(x("Sztuka współczesna", 40, 35));
            r.save(x("Historia miasta", 60, 25));
            r.save(x("Nauka dla dzieci", 30, 30));
        }
    }

    private Wystawa x(String n, int l, double cena) {
        Wystawa z = new Wystawa();
        z.setNazwa(n);
        z.setLiczbaDostepnych(l);
        z.setCenaJednostkowa(cena);
        z.setAktywny(true);
        return z;
    }
}
