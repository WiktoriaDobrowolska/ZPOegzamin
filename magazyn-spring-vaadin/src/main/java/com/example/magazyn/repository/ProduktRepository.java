package com.example.magazyn.repository;

import com.example.magazyn.model.Produkt;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ProduktRepository extends JpaRepository<Produkt, Long> {}
