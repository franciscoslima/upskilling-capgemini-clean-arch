package com.upskilling.infra.repository;

import com.upskilling.core.model.Funcionario;
import com.upskilling.core.repository.FuncionarioRepository;
import com.upskilling.infra.db.ConnectionFactory;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class FuncionarioH2Repository implements FuncionarioRepository {

    @Override
    public void salvarFuncionario(String nome, String cargo, double salario) {
        try (Connection conn = ConnectionFactory.getConnection()) {
            String sql = "INSERT INTO funcionario (nome, cargo, salario) VALUES (?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, nome);
            stmt.setString(2, cargo);
            stmt.setDouble(3, salario);
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Problema ao salvar Funcionario no banco de dados.");
        }
    }

    @Override
    public List<Funcionario> buscarFuncionarios() {
        String sql = "SELECT nome, cargo, salario FROM funcionario";
        List<Funcionario> funcionarios = new ArrayList<>();

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                String nome = rs.getString("nome");
                String cargo = rs.getString("cargo");
                double salario = rs.getDouble("salario");
                funcionarios.add(new Funcionario(nome, cargo, salario));
            }

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar funcionários", e);
        }

        return funcionarios;
    }
}

