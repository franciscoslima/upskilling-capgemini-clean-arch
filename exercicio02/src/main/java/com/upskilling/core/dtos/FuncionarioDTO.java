package com.upskilling.core.dtos;

import com.upskilling.core.model.Funcionario;

public record FuncionarioDTO(
        String nome,
        String cargo,
        double salario
) {
    public static FuncionarioDTO fromEntity(Funcionario funcionario) {
        return new FuncionarioDTO(
                funcionario.getNome(),
                funcionario.getCargo(),
                funcionario.getSalario()
        );
    }

    @Override
    public String toString() {
        return String.format(
                "Nome: %s | Cargo: %s | Salário: R$ %.2f", nome, cargo, salario
        );
    }
}
