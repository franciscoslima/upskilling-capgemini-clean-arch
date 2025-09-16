package com.upskilling.infra.repository;

import com.upskilling.core.model.Quarto;
import com.upskilling.core.repository.QuartoRepository;
import com.upskilling.infra.db.ConnectionFactory;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class QuartoH2Repository implements QuartoRepository {

    @Override
    public void cadastrarQuarto(int numero, String tipo, Quarto.StatusEnum status) {
        String sql = "INSERT INTO quartos (numero, tipo, status) VALUES (?, ?, ?)";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, numero);
            stmt.setString(2, tipo);
            stmt.setString(3, status.name());

            stmt.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao cadastrar quarto no banco", e);
        }
    }


    @Override
    public List<Quarto> buscarQuartos() {
        String sql = "SELECT numero, tipo, status FROM quartos";
        List<Quarto> quartos = new ArrayList<>();

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                int numero = rs.getInt("numero");
                String tipo = rs.getString("tipo");
                String statusStr = rs.getString("status");

                Quarto.StatusEnum status = Quarto.StatusEnum.valueOf(statusStr);
                quartos.add(new Quarto(numero, tipo, status));
            }

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar quartos", e);
        }

        return quartos;
    }

    @Override
    public void reservarQuarto(int numeroDoQuarto) {
        String sql = "UPDATE quartos SET status = ? WHERE numero = ?";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, Quarto.StatusEnum.OCUPADO.toString());
            stmt.setInt(2, numeroDoQuarto);

            int linhasAfetadas = stmt.executeUpdate();

            if (linhasAfetadas == 0) {
                throw new RuntimeException("Quarto não encontrado para atualizar status");
            }

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao atualizar status do quarto", e);
        }
    }
}
