package com.example.Automotora.models.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name = "marca")

public class Marca {

    @Id
    //Genera un numero identificador automático
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id_marca;

    @Column(nullable = false)
    private String nombre_marca;
}
