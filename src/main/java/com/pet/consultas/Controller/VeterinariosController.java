
package com.pet.consultas.Controller;

import java.util.List;
import java.util.Optional;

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

import com.pet.consultas.Models.Veterinarios;
import com.pet.consultas.Repository.VeterinariosRepository;

@RestController
@RequestMapping("/veterinarios")
public class VeterinariosController {

    private final VeterinariosRepository veterinariosRepository;

    public VeterinariosController(VeterinariosRepository veterinariosRepository) {
        this.veterinariosRepository = veterinariosRepository;
    }

    // ==============================
    // CADASTRAR VETERINÁRIOS
    // ==============================
    @PostMapping("/cadastrar-veterinarios")
    public ResponseEntity<Veterinarios> cadastrarVeterinarios(
            @RequestBody Veterinarios veterinarios) {

        veterinarios.setId(null);

        Veterinarios resposta = veterinariosRepository.save(veterinarios);

        return new ResponseEntity<>(resposta, HttpStatus.CREATED);
    }

    // ==============================
    // LISTAR VETERINÁRIOS
    // ==============================
    @GetMapping("/listar-veterinarios")
    public ResponseEntity<List<Veterinarios>> listarVeterinarios() {

        List<Veterinarios> veterinarios = veterinariosRepository.findAll();

        return ResponseEntity.ok(veterinarios);
    }

    
    // ==============================
    // DELETAR VETERINÁRIOS
    // ==============================
    @DeleteMapping("/deletar-veterinarios/{id}")
    public ResponseEntity<Void> deletarVeterinarios(@PathVariable Long id) {

        boolean existe = veterinariosRepository.existsById(id);

        if (existe) {

            veterinariosRepository.deleteById(id);

            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.notFound().build();
    }


    // ==============================
    // ATUALIZAR VETERINÁRIOS
    // ==============================
    @PutMapping("/atualizar-veterinarios/{id}")
    public ResponseEntity<Veterinarios> atualizarVeterinarios(
            @PathVariable Long id,
            @RequestBody Veterinarios veterinarios) {

        Optional<Veterinarios> existeVeterinarios = veterinariosRepository.findById(id);

        if (existeVeterinarios.isPresent()) {

            Veterinarios atualizaVeterinarios = existeVeterinarios.get();

            atualizaVeterinarios.setNome(veterinarios.getNome());
            atualizaVeterinarios.setCrmv(veterinarios.getCrmv());
            atualizaVeterinarios.setEspecialidade(veterinarios.getEspecialidade());
            atualizaVeterinarios.setTelefone(veterinarios.getTelefone());

            Veterinarios resposta = veterinariosRepository.save(atualizaVeterinarios);

            return ResponseEntity.ok(resposta);
        }

        return ResponseEntity.notFound().build();
    }

    
}
