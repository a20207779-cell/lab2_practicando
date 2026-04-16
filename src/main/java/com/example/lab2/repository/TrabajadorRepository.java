package com.example.lab2.repository;


import com.example.lab2.entity.Trabajador;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TrabajadorRepository extends JpaRepository<Trabajador, String> {
    List<Trabajador> findBySedeIdsede(Integer idsede);

}