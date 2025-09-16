package com.upskilling.core.repository;

import com.upskilling.core.model.Funcionario;

import java.util.List;

public interface FuncionarioRepository {
    void salvarFuncionario(String nome, String cargo, double salario);
    List<Funcionario> buscarFuncionarios();
}
