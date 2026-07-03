package com.example.wizyty.controller;

import java.time.LocalDateTime;

public record WizytaRequest(Long zasobId, LocalDateTime dataOd, LocalDateTime dataDo, int ilosc) {}
