package com.example.akademik.controller;

import java.time.LocalDate;

public record ZakwaterowanieRequest(Long zasobId, LocalDate dataOd, LocalDate dataDo, int ilosc) {}
