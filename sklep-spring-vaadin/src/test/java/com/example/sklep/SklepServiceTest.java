package com.example.sklep;
import com.example.sklep.model.*;
import com.example.sklep.repository.*;
import com.example.sklep.service.SklepService;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class SklepServiceTest {
    @Mock ProduktRepository produkty; @Mock ZamowienieRepository zamowienia;
    @Mock KuponRabatowyRepository kupony; @InjectMocks SklepService service;

    @Test void powinienPoliczycSumeKoszyka() {
        assertEquals(250, service.obliczSumeKoszyka(List.of(pozycja(100, 2, 5), pozycja(50, 1, 5))));
    }
    @Test void powinienWykrycBrakStanuMagazynowego() {
        assertFalse(service.czyStanWystarczajacy(List.of(pozycja(100, 3, 2))));
    }
    @Test void powinienDacRabat5Procent() { assertEquals(0.05, service.obliczProcentRabatu(250)); }
    @Test void powinienDacRabat10Procent() { assertEquals(0.10, service.obliczProcentRabatu(600)); }
    @Test void powinienDoliczycDostawe() { assertEquals(15, service.obliczKosztDostawy(200)); }
    @Test void powinienDacDarmowaDostawe() { assertEquals(0, service.obliczKosztDostawy(350)); }
    @Test void powinienZmniejszycStanProduktuPoZamowieniu() {
        Produkt p = produkt(100, 5); p.setId(1L);
        when(produkty.findById(1L)).thenReturn(Optional.of(p));
        when(kupony.findAll()).thenReturn(List.of());
        when(zamowienia.save(any())).thenAnswer(i -> i.getArgument(0));
        service.zlozZamowienie("klient", Map.of(1L, 2), null);
        assertEquals(3, p.getStanMagazynowy());
    }
    private PozycjaKoszyka pozycja(double cena, int ilosc, int stan) {
        PozycjaKoszyka p = new PozycjaKoszyka(); p.setProdukt(produkt(cena, stan)); p.setIlosc(ilosc); return p;
    }
    private Produkt produkt(double cena, int stan) {
        Produkt p = new Produkt(); p.setCena(cena); p.setStanMagazynowy(stan); return p;
    }
}
