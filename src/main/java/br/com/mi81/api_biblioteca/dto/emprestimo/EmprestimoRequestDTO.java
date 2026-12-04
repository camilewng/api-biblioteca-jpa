package br.com.mi81.api_biblioteca.dto.emprestimo;

import br.com.mi81.api_biblioteca.entity.AlunoEntity;
import br.com.mi81.api_biblioteca.entity.LivroEntity;
import jakarta.persistence.Column;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

import java.math.BigDecimal;
import java.time.LocalDate;

public record EmprestimoRequestDTO(
        Integer id,
        AlunoEntity aluno,
        LocalDate dataDevolucao,
        BigDecimal multas,
        String nomeFuncionario,
        Integer numCopia) {
}
