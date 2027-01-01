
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

import com.pet.consultas.Models.Pets;
import com.pet.consultas.Repository.PetsRepository;

@RestController
@RequestMapping("/pets")
public class PetsController {

    @Autowired
    PetsRepository petsRepository;

    // ==============================
    // CADASTRAR PET
    // ==============================
    @PostMapping("/cadastrar-pet")
    public ResponseEntity<Pets> cadastrarPet(@RequestBody Pets pets) {

        pets.setId(null);

        Pets resposta = petsRepository.save(pets);

        return new ResponseEntity<>(resposta, HttpStatus.CREATED);
    }

    // ==============================
    // LISTAR PETS
    // ==============================
    @GetMapping("/listar-pet")
    public ResponseEntity<List<Pets>> listarPets() {

        List<Pets> pets = petsRepository.findAll();

        return ResponseEntity.ok(pets);
    }

    // ==============================
    // DELETAR PET
    // ==============================
    @DeleteMapping("/deletar-pets/{id}")
    public ResponseEntity<Void> deletarPets(@PathVariable Long id) {

        boolean existe = petsRepository.existsById(id);

        if (existe) {

            petsRepository.deleteById(id);

            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.notFound().build();
    }

    // ==============================
    // ATUALIZAR PET
    // ==============================
    @PutMapping("/atualizar-pets/{id}")
    public ResponseEntity<Pets> atualizarPets(
            @PathVariable Long id,
            @RequestBody Pets pet) {

        Optional<Pets> existePets = petsRepository.findById(id);

        if (existePets.isPresent()) {

            Pets atualizaPet = existePets.get();

            atualizaPet.setNome(pet.getNome());
            atualizaPet.setEspecie(pet.getEspecie());
            atualizaPet.setRaca(pet.getRaca());
            atualizaPet.setDataNascimento(pet.getDataNascimento());
            atualizaPet.setPeso(pet.getPeso());
            atualizaPet.setSexo(pet.getSexo());
            atualizaPet.setTutor(pet.getTutor());

            Pets resposta = petsRepository.save(atualizaPet);

            return ResponseEntity.ok(resposta);
        }

        return ResponseEntity.notFound().build();
    }
    
}
