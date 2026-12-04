package br.com.mi81.api_biblioteca.dto.livro;

import java.math.BigDecimal;

public record LivroRequestDTO(
        Integer id,
        String titulo,
        String autor,
        Integer copias,
        String isbn,
        BigDecimal valorPago) {
}
