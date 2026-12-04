package br.com.mi81.api_biblioteca.dto.emprestimo;

import br.com.mi81.api_biblioteca.entity.AlunoEntity;
import br.com.mi81.api_biblioteca.entity.LivroEntity;

import java.math.BigDecimal;
import java.time.LocalDate;

public record EmprestimoResponseDTO(
        Integer id,
        AlunoEntity aluno,
        LivroEntity livro,
        LocalDate dataEmprestimo,
        LocalDate dataDevolucao,
        BigDecimal multas,
        String nomeFuncionario,
        Integer numCopia
) {
}
