package com.example.sklep.repository;

import com.example.sklep.model.Produkt;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ProduktRepository extends JpaRepository<Produkt, Long> {}
