package com.example.parking.config;

import com.example.parking.model.StrefaParkingowa;
import com.example.parking.repository.StrefaParkingowaRepository;

import org.springframework.boot.*;
import org.springframework.stereotype.*;

@Component
public class DataLoader implements CommandLineRunner {
    private final StrefaParkingowaRepository r;

    public DataLoader(StrefaParkingowaRepository r) {
        this.r = r;
    }

    public void run(String... a) {
        if (r.count() == 0) {
            r.save(x("Strefa A — centrum", 20, 40));
            r.save(x("Strefa B — dworzec", 30, 25));
            r.save(x("Strefa C — obrzeża", 50, 12));
        }
    }

    private StrefaParkingowa x(String n, int l, double cena) {
        StrefaParkingowa z = new StrefaParkingowa();
        z.setNazwa(n);
        z.setLiczbaDostepnych(l);
        z.setCenaJednostkowa(cena);
        z.setAktywny(true);
        return z;
    }
}
