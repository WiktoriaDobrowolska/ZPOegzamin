package com.example.sklep.controller;

import java.util.Map;

public record ZamowienieRequest(Map<Long, Integer> produkty, String kodKuponu) {}
