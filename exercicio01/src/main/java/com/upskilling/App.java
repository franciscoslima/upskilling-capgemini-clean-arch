package com.upskilling;

import com.upskilling.model.Aluno;
import com.upskilling.repository.AlunoRepositoryInMemory;
import com.upskilling.useCase.CadastrarAlunoUseCase;

public class App 
{
    public static void main( String[] args )
    {
        CadastrarAlunoUseCase cadastrarAlunoUseCase = new CadastrarAlunoUseCase(new AlunoRepositoryInMemory());
        cadastrarAlunoUseCase.executar(new Aluno("Francisco", "Upskilling Capgemini"));

    }
}
