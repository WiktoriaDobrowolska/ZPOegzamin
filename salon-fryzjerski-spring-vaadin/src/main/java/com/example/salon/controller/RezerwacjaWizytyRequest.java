package com.example.salon.controller;

import java.time.LocalDateTime;

public record RezerwacjaWizytyRequest(
        Long zasobId, LocalDateTime dataOd, LocalDateTime dataDo, int ilosc) {}
