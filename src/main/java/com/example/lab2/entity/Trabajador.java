package com.example.lab2.entity;
import jakarta.persistence.*;
import lombok.*;


@Entity
@Table(name = "trabajadores")
@Getter
@Setter
public class Trabajador {

    @Id
    @Column(name = "dni", nullable = false, length = 45)
    private String dni;

    @Column(name = "nombres")
    private String nombres;

    @Column(name = "apellidos")
    private String apellidos;

    @Column(name = "correo")
    private String correo;

    @ManyToOne
    @JoinColumn(name = "idsede", nullable = false)
    private Sede sede;
}