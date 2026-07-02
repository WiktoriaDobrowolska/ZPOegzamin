package com.example.restauracja.controller; import java.time.LocalDateTime;
        public record RezerwacjaRequest(LocalDateTime dataOd,LocalDateTime dataDo,int liczbaOsob){}