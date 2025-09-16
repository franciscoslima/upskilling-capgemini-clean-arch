package com.upskilling.core.useCase;

import com.upskilling.core.repository.FuncionarioRepository;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;

class CadastrarFuncionarioUseCaseTest {

    @Test
    void deveCadastrarFuncionarioChamandoRepositorio() {
        FuncionarioRepository repo = mock(FuncionarioRepository.class);
        CadastrarFuncionarioUseCase useCase = new CadastrarFuncionarioUseCase(repo);

        String nome = "Maria";
        String cargo = "Analista";
        double salario = 3500.0;

        useCase.executar(nome, cargo, salario);
        verify(repo).salvarFuncionario(nome, cargo, salario);
    }
}