package com.example.skleponline;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import com.example.skleponline.model.*;
import com.example.skleponline.repository.*;
import com.example.skleponline.service.*;

import org.junit.jupiter.api.*;
import org.mockito.*;

import java.util.*;

class SklepOnlineServiceTest {
    ProduktRepository p = mock(ProduktRepository.class);
    ZamowienieRepository o = mock(ZamowienieRepository.class);
    SklepOnlineService s = new SklepOnlineService(p, o);

    @Test
    void wartoscJestPoprawna() {
        Produkt x = x(100, 20);
        assertEquals(900.0, s.obliczWartosc(x, 10));
    }

    @Test
    void brakStanuBlokuje() {
        Produkt x = x(10, 1);
        x.setId(1L);
        when(p.findById(1L)).thenReturn(Optional.of(x));
        assertThrows(IllegalStateException.class, () -> s.wykonaj("klient", 1L, "ZAMOWIENIE", 2));
    }

    @Test
    void raportPomijaAnulowane() {
        Zamowienie a = new Zamowienie();
        a.setTyp("ZAMOWIENIE");
        a.setWartosc(10);
        a.setStatus("ZREALIZOWANY");
        Zamowienie z = new Zamowienie();
        z.setTyp("ZAMOWIENIE");
        z.setWartosc(100);
        z.setStatus("ANULOWANY");
        when(o.findAll()).thenReturn(List.of(a, z));
        assertEquals(10.0, s.raport().get("ZAMOWIENIE"));
    }

    private Produkt x(double cena, int stan) {
        Produkt x = new Produkt();
        x.setCena(cena);
        x.setStan(stan);
        return x;
    }
}
