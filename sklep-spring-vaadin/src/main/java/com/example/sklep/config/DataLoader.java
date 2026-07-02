package com.example.sklep.config;
import com.example.sklep.model.*;
import com.example.sklep.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.util.List;

@Component
public class DataLoader implements CommandLineRunner {
    private final ProduktRepository produkty;
    private final KuponRabatowyRepository kupony;
    public DataLoader(ProduktRepository produkty, KuponRabatowyRepository kupony) {
        this.produkty = produkty; this.kupony = kupony;
    }
    public void run(String... args) {
        produkty.saveAll(List.of(
                produkt("Słuchawki", 199, 12),
                produkt("Klawiatura", 329, 8),
                produkt("Mysz", 129, 20)));
        KuponRabatowy kupon = new KuponRabatowy();
        kupon.setKod("EGZAMIN10"); kupon.setProcentRabatu(0.10); kupon.setAktywny(true);
        kupony.save(kupon);
    }
    private Produkt produkt(String nazwa, double cena, int stan) {
        Produkt p = new Produkt(); p.setNazwa(nazwa); p.setCena(cena); p.setStanMagazynowy(stan);
        return p;
    }
}
