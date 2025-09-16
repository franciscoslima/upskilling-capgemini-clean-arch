package com.upskilling;

import com.upskilling.core.model.Lanche;
import com.upskilling.core.model.Pedido;
import com.upskilling.core.repository.LancheRepository;
import com.upskilling.core.repository.PedidoRepository;
import com.upskilling.core.useCase.CadastrarLancheUseCase;
import com.upskilling.core.useCase.CriarPedidoUseCase;
import com.upskilling.core.useCase.FinalizarPedidoUseCase;
import com.upskilling.core.useCase.ListarLanchesDisponiveisUseCase;
import com.upskilling.infra.db.ConnectionFactory;
import com.upskilling.infra.repository.LancheH2Repository;
import com.upskilling.infra.repository.PedidoH2Repository;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;

public class App 
{
    public static void main( String[] args )
    {
        try (Connection conn = ConnectionFactory.getConnection();
             Statement stmt = conn.createStatement()) {

            String createLancheTable = """
                CREATE TABLE IF NOT EXISTS lanches (
                    id INT AUTO_INCREMENT PRIMARY KEY,
                    nome VARCHAR(100) NOT NULL,
                    preco DOUBLE NOT NULL,
                    disponibilidade BOOLEAN NOT NULL
                )
            """;
            stmt.execute(createLancheTable);

            String createPedidoTable = """
                CREATE TABLE IF NOT EXISTS pedidos (
                    id INT AUTO_INCREMENT PRIMARY KEY,
                    valor_total DOUBLE NOT NULL,
                    status VARCHAR(20) NOT NULL
                )
            """;
            stmt.execute(createPedidoTable);

            String createPedidoLancheTable = """
                CREATE TABLE IF NOT EXISTS pedido_lanches (
                    pedido_id INT,
                    lanche_id INT,
                    FOREIGN KEY (pedido_id) REFERENCES pedidos(id),
                    FOREIGN KEY (lanche_id) REFERENCES lanches(id)
                )
            """;
            stmt.execute(createPedidoLancheTable);

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao inicializar banco de dados", e);
        }

        LancheRepository lancheRepository = new LancheH2Repository();
        PedidoRepository pedidoRepository = new PedidoH2Repository();

        CadastrarLancheUseCase cadastrarLancheUseCase = new CadastrarLancheUseCase(lancheRepository);
        ListarLanchesDisponiveisUseCase listarLanchesDisponiveisUseCase = new ListarLanchesDisponiveisUseCase(lancheRepository);

        CriarPedidoUseCase criarPedidoUseCase = new CriarPedidoUseCase(pedidoRepository);
        FinalizarPedidoUseCase finalizarPedidoUseCase = new FinalizarPedidoUseCase(pedidoRepository);

        Lanche hamburguer = cadastrarLancheUseCase.executar("Hamburguer", 25, true);
        Lanche pizza = cadastrarLancheUseCase.executar("Pizza", 50, true);
        Lanche sushi = cadastrarLancheUseCase.executar("Sushi", 70, true);
        Lanche sorvete = cadastrarLancheUseCase.executar("Sorvete", 15, false);

        listarLanchesDisponiveisUseCase.executar();

        Pedido pedido = criarPedidoUseCase.executar(List.of(pizza));
        System.out.println("\nPedido criado:");
        System.out.println(pedido);

        try {
            pedido.adicionarLanche(sorvete);
        } catch (RuntimeException e) {
            System.out.println("\nErro: " + e.getMessage());
        }

        pedido.adicionarLanche(sushi);
        System.out.println("\nPedido após adicionar sushi:");
        System.out.println(pedido);

        Pedido pedidoFinalizado = finalizarPedidoUseCase.executar(pedido);
        System.out.println("\nPedido finalizado:");
        System.out.println(pedidoFinalizado);

        try {
            pedidoFinalizado.adicionarLanche(hamburguer);
        } catch (RuntimeException e) {
            System.out.println("\nErro: " + e.getMessage());
        }
    }
}
