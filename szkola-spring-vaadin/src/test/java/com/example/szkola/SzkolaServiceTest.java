package com.example.szkola;

import static org.junit.jupiter.api.Assertions.*;

import com.example.szkola.model.*;
import com.example.szkola.repository.*;
import com.example.szkola.service.*;

import org.junit.jupiter.api.*;
import org.mockito.*;

import java.util.*;

class SzkolaServiceTest {
    SzkolaService s =
            new SzkolaService(
                    Mockito.mock(UczenRepository.class),
                    Mockito.mock(PrzedmiotRepository.class),
                    Mockito.mock(OcenaRepository.class));

    @Test
    void liczySredniaWazona() {
        assertEquals(4.67, s.sredniaWazona(List.of(o(4, 1), o(5, 2))));
    }

    @Test
    void brakOcenDajeWyjatek() {
        assertThrows(IllegalArgumentException.class, () -> s.sredniaWazona(List.of()));
    }

    @Test
    void blednaOcenaDajeWyjatek() {
        assertThrows(IllegalArgumentException.class, () -> s.dodaj(1L, 1L, 7, 1, ""));
    }

    private Ocena o(double v, int w) {
        Ocena o = new Ocena();
        o.setWartosc(v);
        o.setWaga(w);
        return o;
    }
}
