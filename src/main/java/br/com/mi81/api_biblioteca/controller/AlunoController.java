package br.com.mi81.api_biblioteca.controller;

import br.com.mi81.api_biblioteca.dto.aluno.AlunoResponseDTO;
import br.com.mi81.api_biblioteca.service.AlunoService;
import org.hibernate.query.Page;
import org.springframework.data.web.PageableDefault;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.awt.print.Pageable;

@RestController
@RequestMapping("api-biblioteca/v1/alunos")
public class AlunoController {

    private final AlunoService alunoService;

    public AlunoController(AlunoService alunoService){
        this.alunoService = alunoService;
    }

    @GetMapping ("/{id}")
    public Page<AlunoResponseDTO> buscarId(@PathVariable Integer alunoId, @PageableDefault(size = 10)){
        return AlunoService
    }

}
