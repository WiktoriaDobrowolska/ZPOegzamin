package com.example.muzeum.controller;

import java.time.LocalDateTime;

public record RezerwacjaBiletuRequest(
        Long zasobId, LocalDateTime dataOd, LocalDateTime dataDo, int ilosc) {}
