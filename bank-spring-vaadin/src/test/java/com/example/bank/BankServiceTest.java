package com.example.bank;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import com.example.bank.model.*;
import com.example.bank.repository.*;
import com.example.bank.service.*;

import org.junit.jupiter.api.*;
import org.mockito.*;

import java.util.*;

class BankServiceTest {
    KontoRepository k = mock(KontoRepository.class);
    TransakcjaRepository t = mock(TransakcjaRepository.class);
    BankService s = new BankService(k, t);

    @Test
    void duzaWyplataMaProwizje() {
        assertEquals(20, s.oplata("WYPLATA", 2000));
    }

    @Test
    void wplataNieMaProwizji() {
        assertEquals(0, s.oplata("WPLATA", 2000));
    }

    @Test
    void brakSrodkowBlokuje() {
        Konto x = new Konto();
        x.setSaldo(100);
        when(k.findById(1L)).thenReturn(Optional.of(x));
        assertThrows(IllegalStateException.class, () -> s.wykonaj(1L, "WYPLATA", 200));
    }

    @Test
    void uzytkownikWidziSwojeKonta() {
        Konto a = new Konto();
        a.setNazwaUzytkownika("klient");
        a.setAktywne(true);
        Konto b = new Konto();
        b.setNazwaUzytkownika("admin");
        b.setAktywne(true);
        when(k.findAll()).thenReturn(List.of(a, b));
        assertEquals(1, s.mojeKonta("klient").size());
    }
}
