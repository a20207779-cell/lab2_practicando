package com.example.lab2.entity;
import jakarta.persistence.*;
import lombok.*;


@Entity
@Table(name = "sedes")
@Getter
@Setter
public class Sede {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idsede")
    private Integer idsede;

    @Column(name = "nombreSede", nullable = false)
    private String nombreSede;

    @Column(name = "direccion", nullable = false)
    private String direccion;
}

