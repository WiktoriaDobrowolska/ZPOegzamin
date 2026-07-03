package com.example.sprzetsportowy.controller;

import java.time.LocalDate;

public record WypozyczenieSprzetuRequest(
        Long zasobId, LocalDate dataOd, LocalDate dataDo, int ilosc) {}
