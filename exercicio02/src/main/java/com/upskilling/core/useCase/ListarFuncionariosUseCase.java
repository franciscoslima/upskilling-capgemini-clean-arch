package com.upskilling.core.useCase;

import com.upskilling.core.dtos.FuncionarioDTO;
import com.upskilling.core.model.Funcionario;
import com.upskilling.core.repository.FuncionarioRepository;

import java.util.List;

public class ListarFuncionariosUseCase {
    private FuncionarioRepository funcionarioRepository;

    public ListarFuncionariosUseCase(FuncionarioRepository funcionarioRepository) {
        this.funcionarioRepository = funcionarioRepository;
    }

    public List<FuncionarioDTO> executar() {
        List<FuncionarioDTO> funcionarios = funcionarioRepository
                .buscarFuncionarios()
                .stream()
                .map(FuncionarioDTO::fromEntity)
                .toList();;

        System.out.println("## Lista de Funcionários ##");
        funcionarios.forEach(System.out::println);
        return funcionarios;
    }
}
