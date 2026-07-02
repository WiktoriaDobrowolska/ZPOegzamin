package com.example.sklep.service;

import com.example.sklep.model.*;
import com.example.sklep.repository.*;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class SklepService {
    private final ProduktRepository produktRepository;
    private final ZamowienieRepository zamowienieRepository;
    private final KuponRabatowyRepository kuponRepository;

    public SklepService(ProduktRepository produktRepository,
                        ZamowienieRepository zamowienieRepository,
                        KuponRabatowyRepository kuponRepository) {
        this.produktRepository = produktRepository;
        this.zamowienieRepository = zamowienieRepository;
        this.kuponRepository = kuponRepository;
    }

    public List<Produkt> pobierzProdukty() { return produktRepository.findAll(); }
    public List<Zamowienie> pobierzZamowienia() { return zamowienieRepository.findAll(); }
    public List<Zamowienie> pobierzMoje(String uzytkownik) {
        return zamowienieRepository.findAll().stream()
                .filter(z -> uzytkownik.equals(z.getNazwaUzytkownika())).toList();
    }

    public double obliczSumeKoszyka(List<PozycjaKoszyka> pozycje) {
        return pozycje.stream()
                .mapToDouble(p -> p.getIlosc() * p.getProdukt().getCena())
                .sum();
    }

    public boolean czyStanWystarczajacy(List<PozycjaKoszyka> pozycje) {
        return pozycje.stream()
                .allMatch(p -> p.getProdukt().getStanMagazynowy() >= p.getIlosc());
    }

    public double obliczProcentRabatu(double suma) {
        return List.of(new ProgRabatowy(500, 0.10), new ProgRabatowy(200, 0.05)).stream()
                .filter(prog -> suma > prog.kwota())
                .map(ProgRabatowy::rabat)
                .findFirst()
                .orElse(0.0);
    }

    public double obliczKosztDostawy(double suma) {
        return suma > 300 ? 0 : 15;
    }

    public double obliczCeneKoncowa(List<PozycjaKoszyka> pozycje, KuponRabatowy kupon) {
        double suma = obliczSumeKoszyka(pozycje);
        double poRabacieKwotowym = suma * (1 - obliczProcentRabatu(suma));
        double rabatKuponu = kupon != null && kupon.isAktywny() ? kupon.getProcentRabatu() : 0;
        return poRabacieKwotowym * (1 - rabatKuponu) + obliczKosztDostawy(suma);
    }

    @Transactional
    public Zamowienie zlozZamowienie(String uzytkownik,
                                     Map<Long, Integer> produkty,
                                     String kodKuponu) {
        List<PozycjaKoszyka> pozycje = produkty.entrySet().stream()
                .map(wpis -> pozycja(
                        produktRepository.findById(wpis.getKey())
                                .orElseThrow(() -> new RuntimeException("Nie znaleziono produktu")),
                        wpis.getValue()))
                .toList();

        if (!czyStanWystarczajacy(pozycje)) {
            throw new RuntimeException("Brak wystarczającego stanu magazynowego");
        }

        KuponRabatowy kupon = kuponRepository.findAll().stream()
                .filter(k -> k.isAktywny() && k.getKod().equalsIgnoreCase(kodKuponu == null ? "" : kodKuponu))
                .findFirst().orElse(null);

        Zamowienie zamowienie = new Zamowienie();
        zamowienie.setNazwaUzytkownika(uzytkownik);
        zamowienie.setKuponRabatowy(kupon);
        zamowienie.setCenaKoncowa(obliczCeneKoncowa(pozycje, kupon));
        zamowienie.setStatus("ZLOZONE");

        List<PozycjaZamowienia> pozycjeZamowienia = pozycje.stream()
                .map(p -> pozycjaZamowienia(p, zamowienie))
                .toList();
        zamowienie.setPozycje(pozycjeZamowienia);

        pozycje.stream().forEach(p -> {
            Produkt produkt = p.getProdukt();
            produkt.setStanMagazynowy(produkt.getStanMagazynowy() - p.getIlosc());
            produktRepository.save(produkt);
        });
        return zamowienieRepository.save(zamowienie);
    }

    public Zamowienie anuluj(Long id) {
        Zamowienie z = zamowienieRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Nie znaleziono zamówienia"));
        z.setStatus("ANULOWANE");
        return zamowienieRepository.save(z);
    }
    public void usun(Long id) { zamowienieRepository.deleteById(id); }
    public double raportSprzedazy() {
        return zamowienieRepository.findAll().stream()
                .filter(z -> !"ANULOWANE".equals(z.getStatus()))
                .mapToDouble(Zamowienie::getCenaKoncowa).sum();
    }

    private PozycjaKoszyka pozycja(Produkt produkt, int ilosc) {
        PozycjaKoszyka p = new PozycjaKoszyka();
        p.setProdukt(produkt); p.setIlosc(ilosc);
        return p;
    }
    private PozycjaZamowienia pozycjaZamowienia(PozycjaKoszyka p, Zamowienie z) {
        PozycjaZamowienia wynik = new PozycjaZamowienia();
        wynik.setProdukt(p.getProdukt()); wynik.setIlosc(p.getIlosc());
        wynik.setCenaJednostkowa(p.getProdukt().getCena()); wynik.setZamowienie(z);
        return wynik;
    }
    private record ProgRabatowy(double kwota, double rabat) {}
}
