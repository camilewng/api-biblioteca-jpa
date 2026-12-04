package br.com.mi81.api_biblioteca.dto.aluno;

import br.com.mi81.api_biblioteca.entity.EmprestimoEntity;
import java.util.List;

public record AlunoResponseDTO(
        Integer id,
        String nome,
        String email,
        String telefone,
        String celular,
        List<Integer> emprestimosId) {
}
