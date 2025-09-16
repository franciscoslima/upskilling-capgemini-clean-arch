package com.upskilling.infra.repository;

import com.upskilling.core.model.Lanche;
import com.upskilling.core.repository.LancheRepository;
import com.upskilling.infra.db.ConnectionFactory;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.ArrayList;

public class LancheH2Repository implements LancheRepository {
    @Override
    public Lanche cadastrarLanche(String nome, double preco, boolean disponibilidade) {
        String sql = "INSERT INTO lanches (nome, preco, disponibilidade) VALUES (?, ?, ?)";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, nome);
            stmt.setDouble(2, preco);
            stmt.setBoolean(3, disponibilidade);
            stmt.executeUpdate();

            ResultSet rs = stmt.getGeneratedKeys();

            int lancheId = -1;
            if (rs.next()) {
                lancheId = rs.getInt(1);
            }
            Lanche lanche = new Lanche(nome, preco, disponibilidade);
            lanche.setId(lancheId);
            return lanche;

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao cadastrar lanche no banco", e);
        }
    }

    @Override
    public List<Lanche> buscarLanchesDisponiveis() {
        String sql = "SELECT id, nome, preco, disponibilidade FROM lanches WHERE disponibilidade = TRUE";
        List<Lanche> lanches = new ArrayList<>();

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                String nome = rs.getString("nome");
                double preco = rs.getDouble("preco");
                boolean disponibilidade = rs.getBoolean("disponibilidade");

                lanches.add(new Lanche(nome, preco, disponibilidade));
            }

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar lanches disponíveis", e);
        }

        return lanches;
    }
}
