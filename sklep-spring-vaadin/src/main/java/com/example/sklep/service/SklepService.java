package com.example.sklep.service;

import com.example.sklep.model.*;
import com.example.sklep.repository.*;

import jakarta.transaction.Transactional;

import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class SklepService {
    private final ProduktRepository produkty;
    private final ZamowienieRepository zamowienia;

    public SklepService(ProduktRepository produkty, ZamowienieRepository zamowienia) {
        this.produkty = produkty;
        this.zamowienia = zamowienia;
    }

    public List<Produkt> pobierzProdukty() {
        return produkty.findAll().stream()
                .filter(p -> p.getStanMagazynowy() > 0)
                .sorted(Comparator.comparingDouble(Produkt::getCena))
                .toList();
    }

    public List<Zamowienie> pobierzZamowienia() {
        return zamowienia.findAll();
    }

    public List<Zamowienie> pobierzMoje(String uzytkownik) {
        return zamowienia.findAll().stream()
                .filter(z -> uzytkownik.equals(z.getNazwaUzytkownika()))
                .toList();
    }

    public double obliczSume(List<PozycjaZamowienia> pozycje) {
        return pozycje.stream().mapToDouble(p -> p.getIlosc() * p.getCenaJednostkowa()).sum();
    }

    public double obliczProcentRabatu(double suma) {
        return suma > 500 ? 0.10 : suma > 200 ? 0.05 : 0.0;
    }

    public double obliczKosztDostawy(double suma) {
        return suma > 300 ? 0 : 15;
    }

    public double obliczCeneKoncowa(List<PozycjaZamowienia> pozycje) {
        double suma = obliczSume(pozycje);
        return suma * (1 - obliczProcentRabatu(suma)) + obliczKosztDostawy(suma);
    }

    @Transactional
    public Zamowienie zlozZamowienie(
            String uzytkownik, Map<Long, Integer> wybraneProdukty, String nieuzywanyKodKuponu) {
        Zamowienie zamowienie = new Zamowienie();
        zamowienie.setNazwaUzytkownika(uzytkownik);
        zamowienie.setStatus("ZLOZONE");

        List<PozycjaZamowienia> pozycje =
                wybraneProdukty.entrySet().stream()
                        .map(wpis -> utworzPozycje(wpis.getKey(), wpis.getValue(), zamowienie))
                        .toList();

        boolean stanWystarczajacy =
                pozycje.stream().allMatch(p -> p.getProdukt().getStanMagazynowy() >= p.getIlosc());
        if (!stanWystarczajacy) {
            throw new IllegalStateException("Brak wystarczającego stanu magazynowego");
        }

        pozycje.forEach(
                p -> {
                    Produkt produkt = p.getProdukt();
                    produkt.setStanMagazynowy(produkt.getStanMagazynowy() - p.getIlosc());
                    produkty.save(produkt);
                });

        zamowienie.setPozycje(pozycje);
        zamowienie.setCenaKoncowa(obliczCeneKoncowa(pozycje));
        return zamowienia.save(zamowienie);
    }

    private PozycjaZamowienia utworzPozycje(Long produktId, int ilosc, Zamowienie zamowienie) {
        if (ilosc < 1) {
            throw new IllegalArgumentException("Ilość musi być dodatnia");
        }
        Produkt produkt =
                produkty.findById(produktId)
                        .orElseThrow(() -> new IllegalArgumentException("Nie znaleziono produktu"));
        PozycjaZamowienia pozycja = new PozycjaZamowienia();
        pozycja.setProdukt(produkt);
        pozycja.setIlosc(ilosc);
        pozycja.setCenaJednostkowa(produkt.getCena());
        pozycja.setZamowienie(zamowienie);
        return pozycja;
    }

    public Zamowienie anuluj(Long id) {
        Zamowienie zamowienie = zamowienia.findById(id).orElseThrow();
        zamowienie.setStatus("ANULOWANE");
        return zamowienia.save(zamowienie);
    }

    public void usun(Long id) {
        zamowienia.deleteById(id);
    }

    public double raportSprzedazy() {
        return zamowienia.findAll().stream()
                .filter(z -> !"ANULOWANE".equals(z.getStatus()))
                .mapToDouble(Zamowienie::getCenaKoncowa)
                .sum();
    }
}
