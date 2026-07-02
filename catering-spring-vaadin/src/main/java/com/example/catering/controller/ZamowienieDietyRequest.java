package com.example.catering.controller;

import java.time.LocalDate;
import java.util.Set;

public record ZamowienieDietyRequest(
        int wymaganeKalorie,
        boolean wege,
        boolean bezGlutenu,
        boolean bezLaktozy,
        Set<Long> wykluczoneAlergeny,
        LocalDate dataOd,
        LocalDate dataDo
) {
}
