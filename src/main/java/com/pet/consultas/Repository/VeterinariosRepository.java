
package com.pet.consultas.Repository;


import com.pet.consultas.Models.Veterinarios;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;


@Repository
public interface VeterinariosRepository extends JpaRepository<Veterinarios, Long> {

    

    Optional<Veterinarios> findByCrmv(String crmv);

    List<Veterinarios> findByNomeContainingIgnoreCase(String nome);
}