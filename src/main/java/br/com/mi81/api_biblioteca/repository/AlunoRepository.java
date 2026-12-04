package br.com.mi81.api_biblioteca.repository;

import br.com.mi81.api_biblioteca.entity.AlunoEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AlunoRepository extends JpaRepository<AlunoEntity, Integer> {
    Optional<AlunoEntity> buscarId(Integer id);

    boolean existeId(Integer id);
}
