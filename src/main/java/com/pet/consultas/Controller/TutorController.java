
package com.pet.consultas.Controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.pet.consultas.Models.Tutor;
import com.pet.consultas.Repository.TutorRepository;

@RestController
@RequestMapping("/Tutor")
public class TutorController {

    @Autowired
    TutorRepository tutorRepository;

    // ==============================
    // CADASTRAR TUTOR
    // ==============================
    @PostMapping("/cadastrar-tutor")
    public ResponseEntity<Tutor> cadastrarTutor(@RequestBody Tutor tutor) {

        tutor.setId(null);

        Tutor resposta = tutorRepository.save(tutor);

        return new ResponseEntity<>(resposta, HttpStatus.CREATED);
    }

    // ==============================
    // LISTAR TUTOR
    // ==============================
    @GetMapping("/listar-Tutor")
    public ResponseEntity<List<Tutor>> listarTutor() {

        List<Tutor> tutor = tutorRepository.findAll();

        return ResponseEntity.ok(tutor);
    }

    // ==============================
    // DELETAR TUTOR
    // ==============================
    @DeleteMapping("/deletar-Tutor/{id}")
    public ResponseEntity<Void> deletarTutor(@PathVariable Long id) {

        boolean existe = tutorRepository.existsById(id);

        if (existe) {
            tutorRepository.deleteById(id);
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.notFound().build();
    }

    // ==============================
    // ATUALIZAR TUTOR
    // ==============================
    @PutMapping("/atualizar-tutor/{id}")
    public ResponseEntity<Tutor> atualizarTutor(
            @PathVariable Long id,
            @RequestBody Tutor tutor) {

        Optional<Tutor> existeTutor = tutorRepository.findById(id);

        if (existeTutor.isPresent()) {

            Tutor atualizaTutor = existeTutor.get();

            atualizaTutor.setNome(tutor.getNome());
            atualizaTutor.setTelefone(tutor.getTelefone());

            Tutor resposta = tutorRepository.save(atualizaTutor);

            return ResponseEntity.ok(resposta);
        }

        return ResponseEntity.notFound().build();
    }
}
