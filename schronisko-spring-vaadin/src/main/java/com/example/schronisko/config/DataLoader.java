package com.example.schronisko.config;

import com.example.schronisko.model.*;
import com.example.schronisko.repository.*;

import org.springframework.boot.*;
import org.springframework.stereotype.*;

@Component
public class DataLoader implements CommandLineRunner {
    private final ZwierzeRepository r;

    public DataLoader(ZwierzeRepository r) {
        this.r = r;
    }

    public void run(String... a) {
        if (r.count() == 0) {
            r.save(x("Burek", "pies", "DUZY", 6));
            r.save(x("Mila", "kot", "MALY", 2));
            r.save(x("Fado", "pies", "SREDNI", 3));
        }
    }

    private Zwierze x(String i, String g, String r, int w) {
        Zwierze z = new Zwierze();
        z.setImie(i);
        z.setGatunek(g);
        z.setRozmiar(r);
        z.setWiek(w);
        return z;
    }
}
