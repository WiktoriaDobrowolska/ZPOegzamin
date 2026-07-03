package com.example.sklep.repository;

import com.example.sklep.model.Zamowienie;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ZamowienieRepository extends JpaRepository<Zamowienie, Long> {}
