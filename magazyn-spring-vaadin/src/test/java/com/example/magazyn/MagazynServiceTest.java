package com.example.magazyn;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import com.example.magazyn.model.*;
import com.example.magazyn.repository.*;
import com.example.magazyn.service.*;

import org.junit.jupiter.api.*;
import org.mockito.*;

import java.util.*;

class MagazynServiceTest {
    ProduktRepository p = mock(ProduktRepository.class);
    RuchMagazynowyRepository o = mock(RuchMagazynowyRepository.class);
    MagazynService s = new MagazynService(p, o);

    @Test
    void wartoscJestPoprawna() {
        Produkt x = x(100, 20);
        assertEquals(1000.0, s.obliczWartosc(x, 10));
    }

    @Test
    void brakStanuBlokuje() {
        Produkt x = x(10, 1);
        x.setId(1L);
        when(p.findById(1L)).thenReturn(Optional.of(x));
        assertThrows(IllegalStateException.class, () -> s.wykonaj("klient", 1L, "WYDANIE", 2));
    }

    @Test
    void raportPomijaAnulowane() {
        RuchMagazynowy a = new RuchMagazynowy();
        a.setTyp("WYDANIE");
        a.setWartosc(10);
        a.setStatus("ZREALIZOWANY");
        RuchMagazynowy z = new RuchMagazynowy();
        z.setTyp("WYDANIE");
        z.setWartosc(100);
        z.setStatus("ANULOWANY");
        when(o.findAll()).thenReturn(List.of(a, z));
        assertEquals(10.0, s.raport().get("WYDANIE"));
    }

    private Produkt x(double cena, int stan) {
        Produkt x = new Produkt();
        x.setCena(cena);
        x.setStan(stan);
        return x;
    }
}
