package com.example.sklep;

import com.example.sklep.model.*;
import com.example.sklep.repository.*;
import com.example.sklep.service.SklepService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class SklepServiceTest {
    private final ProduktRepository produkty = mock(ProduktRepository.class);
    private final ZamowienieRepository zamowienia = mock(ZamowienieRepository.class);
    private final SklepService service = new SklepService(produkty, zamowienia);

    @Test
    void liczySumePozycji() {
        assertEquals(250, service.obliczSume(List.of(pozycja(100, 2), pozycja(50, 1))));
    }

    @Test
    void naliczaRabatDziesiecProcent() {
        assertEquals(0.10, service.obliczProcentRabatu(600));
    }

    @Test
    void darmowaDostawaPowyzejTrzystu() {
        assertEquals(0, service.obliczKosztDostawy(350));
    }

    @Test
    void zmniejszaStanPoZamowieniu() {
        Produkt produkt = produkt(100, 5);
        produkt.setId(1L);
        when(produkty.findById(1L)).thenReturn(Optional.of(produkt));
        when(zamowienia.save(any())).thenAnswer(i -> i.getArgument(0));

        service.zlozZamowienie("klient", Map.of(1L, 2), null);

        assertEquals(3, produkt.getStanMagazynowy());
    }

    private PozycjaZamowienia pozycja(double cena, int ilosc) {
        PozycjaZamowienia pozycja = new PozycjaZamowienia();
        pozycja.setCenaJednostkowa(cena);
        pozycja.setIlosc(ilosc);
        return pozycja;
    }

    private Produkt produkt(double cena, int stan) {
        Produkt produkt = new Produkt();
        produkt.setCena(cena);
        produkt.setStanMagazynowy(stan);
        return produkt;
    }
}
