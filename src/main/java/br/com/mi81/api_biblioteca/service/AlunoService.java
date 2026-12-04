package br.com.mi81.api_biblioteca.service;

import br.com.mi81.api_biblioteca.repository.AlunoRepository;

public class AlunoService {
    private final AlunoRepository alunoRepository;

    public AlunoService(AlunoRepository alunoRepository){
        this.alunoRepository = alunoRepository;
    }


}
