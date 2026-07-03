package com.example.lotnisko;

import static org.junit.jupiter.api.Assertions.*;

import com.example.lotnisko.model.*;
import com.example.lotnisko.repository.OdprawaRepository;
import com.example.lotnisko.service.LotniskoService;

import org.junit.jupiter.api.*;
import org.mockito.Mockito;

import java.util.*;

class LotniskoServiceTest {
    OdprawaRepository r = Mockito.mock(OdprawaRepository.class);
    LotniskoService s = new LotniskoService(r);

    @Test
    void economyDo20NiePlaci() {
        assertEquals(0, s.oplata(b(TypBiletu.ECONOMY), List.of(g(20)), false));
    }

    @Test
    void economy25PlaciZa5() {
        assertEquals(100, s.oplata(b(TypBiletu.ECONOMY), List.of(g(25)), false));
    }

    @Test
    void businessMaWiekszyLimit() {
        assertEquals(0, s.oplata(b(TypBiletu.BUSINESS), List.of(g(25)), false));
    }

    @Test
    void priorytetDolicza50() {
        assertEquals(50, s.oplata(b(TypBiletu.FIRST), List.of(g(10)), true));
    }

    @Test
    void raportSumujeOplaty() {
        Odprawa a = new Odprawa();
        a.setOplata(100);
        a.setStatus("ODPRAWIONY");
        Odprawa z = new Odprawa();
        z.setOplata(500);
        z.setStatus("ANULOWANY");
        Mockito.when(r.findAll()).thenReturn(List.of(a, z));
        assertEquals(100, s.raport());
    }

    Bilet b(TypBiletu t) {
        Bilet b = new Bilet();
        b.setTyp(t);
        return b;
    }

    Bagaz g(double w) {
        Bagaz b = new Bagaz();
        b.setWaga(w);
        return b;
    }
}
