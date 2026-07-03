package com.example.restauracja;

import static org.junit.jupiter.api.Assertions.*;

import com.example.restauracja.model.*;
import com.example.restauracja.repository.*;
import com.example.restauracja.service.RestauracjaService;

import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.*;
import java.util.*;

@ExtendWith(MockitoExtension.class)
class RestauracjaServiceTest {
    @Mock StolikRepository st;
    @Mock RezerwacjaStolikaRepository rez;
    @InjectMocks RestauracjaService s;
    LocalDateTime t = LocalDateTime.of(2026, 7, 1, 18, 0);

    @Test
    void powinienWykrycKolizje() {
        assertTrue(s.kolizja(t, t.plusHours(2), t.plusHours(1), t.plusHours(3)));
    }

    @Test
    void terminPoZakonczeniuNieKoliduje() {
        assertFalse(s.kolizja(t.plusHours(2), t.plusHours(3), t, t.plusHours(2)));
    }

    @Test
    void powinienWybracNajmniejszy() {
        assertEquals(
                2,
                s.najmniejszyWolny(List.of(st(4), st(2)), List.of(), t, t.plusHours(1), 2)
                        .getLiczbaMiejsc());
    }

    @Test
    void anulowanaNieBlokuje() {
        Stolik x = st(2);
        RezerwacjaStolika r = new RezerwacjaStolika();
        r.setStolik(x);
        r.setDataOd(t);
        r.setDataDo(t.plusHours(2));
        r.setStatus("ANULOWANA");
        assertEquals(x, s.najmniejszyWolny(List.of(x), List.of(r), t, t.plusHours(1), 2));
    }

    @Test
    void raportLiczyRezerwacje() {
        Stolik x = st(2);
        x.setNumer("1");
        RezerwacjaStolika r = new RezerwacjaStolika();
        r.setStolik(x);
        r.setStatus("AKTYWNA");
        org.mockito.Mockito.when(rez.findAll()).thenReturn(List.of(r));
        assertEquals(1, s.raport().get("1"));
    }

    private Stolik st(int m) {
        Stolik x = new Stolik();
        x.setLiczbaMiejsc(m);
        return x;
    }
}
