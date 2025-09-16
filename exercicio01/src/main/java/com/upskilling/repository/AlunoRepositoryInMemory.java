package com.upskilling.repository;


import com.upskilling.model.Aluno;

import java.util.ArrayList;
import java.util.List;

public class AlunoRepositoryInMemory implements AlunoRepository {

    private List<Aluno> alunosCadastrados = new ArrayList<>();

    public AlunoRepositoryInMemory() {
    }

    public List<Aluno> getAlunosCadastrados() {
        return alunosCadastrados;
    }

    @Override
    public void salvar(Aluno aluno) {
        alunosCadastrados.add(aluno);
        System.out.println(String.format("""
            Cadastro em Memória
            Aluno: %s
            Curso: %s
            Matrícula: %s
            """, aluno.getNome(), aluno.getCurso(), aluno.getMatricula()));
    }
}
