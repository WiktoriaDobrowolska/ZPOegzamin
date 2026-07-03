package com.example.biblioteka.repository;

import com.example.biblioteka.model.Ksiazka;

import org.springframework.data.jpa.repository.JpaRepository;

public interface KsiazkaRepository extends JpaRepository<Ksiazka, Long> {}
