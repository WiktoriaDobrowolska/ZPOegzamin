package com.example.akademik;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import com.example.akademik.model.*;
import com.example.akademik.repository.*;
import com.example.akademik.service.AkademikService;

import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.*;
import org.mockito.*;
import org.mockito.junit.jupiter.*;

import java.time.LocalDate;
import java.util.*;

@ExtendWith(MockitoExtension.class)
class AkademikServiceTest {
    @Mock PokojRepository z;
    @Mock ZakwaterowanieRepository r;
    @InjectMocks AkademikService s;

    @Test
    void kosztBezRabatuJestPoprawny() {
        Pokoj x = zasob(1L, 100, 5);
        LocalDate od = LocalDate.of(2026, 7, 10);
        assertEquals(300.0, s.obliczKoszt(x, od, od.plusDays(2), 1));
    }

    @Test
    void dlugiTerminMaRabat() {
        Pokoj x = zasob(1L, 100, 5);
        LocalDate od = LocalDate.of(2026, 7, 10);
        assertEquals(640.0, s.obliczKoszt(x, od, od.plusDays(7), 1));
    }

    @Test
    void aktywnyRekordBlokuje() {
        Pokoj x = zasob(1L, 10, 1);
        LocalDate od = LocalDate.of(2026, 7, 10);
        when(z.findAll()).thenReturn(List.of(x));
        when(r.findAll()).thenReturn(List.of(rek(x, od, od.plusDays(2), "AKTYWNY")));
        assertTrue(s.dostepne(od, od.plusDays(2), 1).isEmpty());
    }

    @Test
    void anulowanyNieBlokuje() {
        Pokoj x = zasob(1L, 10, 1);
        LocalDate od = LocalDate.of(2026, 7, 10);
        when(z.findAll()).thenReturn(List.of(x));
        when(r.findAll()).thenReturn(List.of(rek(x, od, od.plusDays(2), "ANULOWANY")));
        assertEquals(1, s.dostepne(od, od.plusDays(2), 1).size());
    }

    private Pokoj zasob(Long id, double cena, int l) {
        Pokoj x = new Pokoj();
        x.setId(id);
        x.setNazwa("Test");
        x.setCenaJednostkowa(cena);
        x.setLiczbaDostepnych(l);
        x.setAktywny(true);
        return x;
    }

    private Zakwaterowanie rek(Pokoj x, LocalDate od, LocalDate doo, String st) {
        Zakwaterowanie r = new Zakwaterowanie();
        r.setPokoj(x);
        r.setDataOd(od);
        r.setDataDo(doo);
        r.setIlosc(1);
        r.setStatus(st);
        return r;
    }
}
