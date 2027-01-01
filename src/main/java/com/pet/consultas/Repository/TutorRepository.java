package com.pet.consultas.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.pet.consultas.Models.Tutor;

public interface TutorRepository extends JpaRepository<Tutor, Long> {

    List<Tutor> findByNomeContainingIgnoreCase(String nome);

}

