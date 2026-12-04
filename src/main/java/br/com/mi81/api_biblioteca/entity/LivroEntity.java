package br.com.mi81.api_biblioteca.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "livro")
public class LivroEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "titulo", length = 50, nullable = false)
    private String titulo;

    @Column(name = "autor", length = 50, nullable = false)
    private String autor;

    @Column(name = "lancamento", nullable = false)
    private LocalDate lancamento;

    @Column(name = "copias", length = 11, nullable = false)
    private Integer copias;

    @Column(name = "ISBN", length = 10, unique = true)
    private String isbn;

    @Column(name = "valor_pago", precision = 6, scale = 2)
    private BigDecimal valorPago;

    @OneToMany(mappedBy = "livro")
    private List<EmprestimoEntity> emprestimos = new ArrayList<>();

    @ManyToOne
    @JoinColumn(name = "assunto_id", nullable = false)
    private TipoLivroEntity assuntoId;
}
