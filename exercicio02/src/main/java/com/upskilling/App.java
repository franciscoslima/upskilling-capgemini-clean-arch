package com.upskilling;

import com.upskilling.core.repository.FuncionarioRepository;
import com.upskilling.core.useCase.CadastrarFuncionarioUseCase;
import com.upskilling.core.useCase.ListarFuncionariosUseCase;
import com.upskilling.infra.db.ConnectionFactory;
import com.upskilling.core.dtos.FuncionarioDTO;
import com.upskilling.infra.repository.FuncionarioH2Repository;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;

public class App {
    public static void main(String[] args) {
        try (Connection conn = ConnectionFactory.getConnection();
            Statement st = conn.createStatement()) {
            st.execute("CREATE TABLE IF NOT EXISTS funcionario (nome VARCHAR(100), cargo VARCHAR(100), salario DOUBLE)");
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao criar tabela no banco de dados");
        }

        FuncionarioRepository repository = new FuncionarioH2Repository();

        CadastrarFuncionarioUseCase cadastrarFuncionarioUseCase = new CadastrarFuncionarioUseCase(repository);
        cadastrarFuncionarioUseCase.executar("Francisco", "Back End Developer", 3000);
        cadastrarFuncionarioUseCase.executar("Thiago", "Front End Developer", 4000);
        cadastrarFuncionarioUseCase.executar("Fabio", "Quality Assurance Analyst", 5000);

        ListarFuncionariosUseCase listarFuncionariosUseCase = new ListarFuncionariosUseCase(repository);
        List<FuncionarioDTO> funcionarioDTOS = listarFuncionariosUseCase.executar();
    }
}