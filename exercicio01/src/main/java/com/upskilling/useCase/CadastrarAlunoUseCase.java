package com.upskilling.useCase;

import com.upskilling.model.Aluno;
import com.upskilling.repository.AlunoRepository;

public class CadastrarAlunoUseCase {

    private AlunoRepository alunoRepository;

    public CadastrarAlunoUseCase(AlunoRepository alunoRepository) {
        this.alunoRepository = alunoRepository;
    }

    public void executar(Aluno aluno) {
        alunoRepository.salvar(aluno);
    }
}
