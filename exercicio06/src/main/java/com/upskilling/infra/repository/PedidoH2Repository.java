package com.upskilling.infra.repository;

import com.upskilling.core.model.Lanche;
import com.upskilling.core.model.Pedido;
import com.upskilling.core.repository.PedidoRepository;
import com.upskilling.infra.db.ConnectionFactory;

import java.sql.*;
import java.util.List;

public class PedidoH2Repository implements PedidoRepository {

    @Override
    public Pedido salvarPedido(List<Lanche> listaLanches, double valorTotal, Pedido.StatusPedido status) {
        String sqlPedido = "INSERT INTO pedidos (valor_total, status) VALUES (?, ?)";
        String sqlPedidoLanche = "INSERT INTO pedido_lanches (pedido_id, lanche_id) VALUES (?, ?)";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmtPedido = conn.prepareStatement(sqlPedido, Statement.RETURN_GENERATED_KEYS)) {

            stmtPedido.setDouble(1, valorTotal);
            stmtPedido.setString(2, status.name());
            stmtPedido.executeUpdate();

            ResultSet rs = stmtPedido.getGeneratedKeys();
            int pedidoId = -1;
            if (rs.next()) {
                pedidoId = rs.getInt(1);
            }

            Pedido pedido = new Pedido();
            pedido.setId(pedidoId);
            pedido.getListaLanches().addAll(listaLanches);
            pedido.calcularValorTotal();

            try (PreparedStatement stmtLanche = conn.prepareStatement(sqlPedidoLanche)) {
                for (Lanche lanche : listaLanches) {
                    stmtLanche.setInt(1, pedidoId);
                    stmtLanche.setInt(2, lanche.getId());
                    stmtLanche.addBatch();
                }
                stmtLanche.executeBatch();
            }

            return pedido;

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao salvar pedido", e);
        }
    }

    @Override
    public Pedido finalizarPedido(Pedido pedido) {
        String sql = "UPDATE pedidos SET status = ? WHERE id = ?";

        try (Connection conn = ConnectionFactory.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, Pedido.StatusPedido.FINALIZADO.toString());
            stmt.setInt(2, pedido.getId());

            int linhasAfetadas = stmt.executeUpdate();
            if (linhasAfetadas == 0) {
                throw new RuntimeException("Pedido não encontrado para finalizar");
            }

            pedido.finalizarPedido();
            return pedido;

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao finalizar pedido", e);
        }
    }
}
