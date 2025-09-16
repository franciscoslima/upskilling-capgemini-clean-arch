package com.upskilling.core.useCase;


import com.upskilling.core.model.Funcionario;
import com.upskilling.core.repository.FuncionarioRepository;

public class CadastrarFuncionarioUseCase {

    private FuncionarioRepository funcionarioRepository;

    public CadastrarFuncionarioUseCase(FuncionarioRepository funcionarioRepository) {
        this.funcionarioRepository = funcionarioRepository;
    }

    public void executar(String nome, String cargo, double salario) {
        funcionarioRepository.salvarFuncionario(nome, cargo, salario);
        System.out.println(String.format("""
                ## Cadastro Realizado ##
                Nome: %s
                Cargo: %s
                Salário: R$ %.2f
                """, nome, cargo, salario));
    }
}
