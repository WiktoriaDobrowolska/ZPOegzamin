package com.example.eventy.controller;

import java.time.LocalDateTime;

public record ZapisRequest(Long zasobId, LocalDateTime dataOd, LocalDateTime dataDo, int ilosc) {}
