package com.upskilling.useCase;

import com.upskilling.model.Aluno;
import com.upskilling.repository.AlunoRepositoryInMemory;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

class CadastrarAlunoUseCaseTest {

    @Test
    void deveSalvarAlunoNoRepositorioInMemory() {
        AlunoRepositoryInMemory repo = new AlunoRepositoryInMemory();
        Aluno aluno = new Aluno("João", "Engenharia");

        repo.salvar(aluno);
        assertTrue(repo.getAlunosCadastrados().contains(aluno));
    }
}