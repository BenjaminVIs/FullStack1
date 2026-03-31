package com.example.Automotora.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.Automotora.models.entities.Marca;

@Repository
public interface MarcaRepository extends JpaRepository<Marca,Integer>{
    
}
