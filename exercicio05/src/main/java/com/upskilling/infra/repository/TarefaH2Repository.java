package com.upskilling.infra.repository;

import com.upskilling.core.model.Tarefa;
import com.upskilling.core.repository.TarefaRepository;
import com.upskilling.infra.db.ConnectionFactory;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class TarefaH2Repository implements TarefaRepository {

    @Override
    public void cadastrarTarefa(int id, String descricao, Tarefa.StatusEnum status) {
        String sql = "INSERT INTO tarefas (id, descricao, status) VALUES (?, ?, ?)";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.setString(2, descricao);
            stmt.setString(3, status.name());

            stmt.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao cadastrar tarefa no banco", e);
        }
    }

    @Override
    public List<Tarefa> buscarTarefasPendentes() {
        String sql = "SELECT id, descricao, status FROM tarefas WHERE status = ?";
        List<Tarefa> tarefas = new ArrayList<>();

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, Tarefa.StatusEnum.PENDENTE.name());

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    int id = rs.getInt("id");
                    String descricao = rs.getString("descricao");
                    String statusStr = rs.getString("status");

                    Tarefa.StatusEnum status = Tarefa.StatusEnum.valueOf(statusStr);
                    tarefas.add(new Tarefa(id, descricao, status));
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar tarefas pendentes", e);
        }

        return tarefas;
    }

    @Override
    public void concluirTarefa(int id) {
        String sql = "UPDATE tarefas SET status = ? WHERE id = ?";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, Tarefa.StatusEnum.CONCLUIDA.name());
            stmt.setInt(2, id);

            int linhasAfetadas = stmt.executeUpdate();

            if (linhasAfetadas == 0) {
                throw new RuntimeException("Tarefa não encontrada para atualizar status");
            }

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao atualizar status da tarefa", e);
        }
    }
}
