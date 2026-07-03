package com.example.kursy.controller;

import java.time.LocalDate;

public record ZapisNaKursRequest(Long zasobId, LocalDate dataOd, LocalDate dataDo, int ilosc) {}
