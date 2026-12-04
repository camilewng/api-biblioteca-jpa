package br.com.mi81.api_biblioteca.dto.livro;

import br.com.mi81.api_biblioteca.entity.TipoLivroEntity;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public record LivroResponseDTO(
        Integer id,
        String titulo,
        String autor,
        LocalDate lancamento,
        Integer copias,
        String isbn,
        BigDecimal valorPago,
        List<Integer> emprestimosId,
        TipoLivroEntity assuntoId
) {
}
