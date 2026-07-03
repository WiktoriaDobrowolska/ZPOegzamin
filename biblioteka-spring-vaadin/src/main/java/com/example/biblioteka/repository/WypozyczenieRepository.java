package com.example.biblioteka.repository;

import com.example.biblioteka.model.Wypozyczenie;

import org.springframework.data.jpa.repository.JpaRepository;

public interface WypozyczenieRepository extends JpaRepository<Wypozyczenie, Long> {}
