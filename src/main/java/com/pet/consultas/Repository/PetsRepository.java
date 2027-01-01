package com.pet.consultas.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.pet.consultas.Models.Pets;

@Repository
public interface PetsRepository extends JpaRepository<Pets, Long> {



    List<Pets> findByNome(String nome);
    List<Pets> findByTutorId(Long tutorId);
    List<Pets> findByNomeContainingIgnoreCase(String nome);
}