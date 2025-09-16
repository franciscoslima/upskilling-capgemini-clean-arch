package com.upskilling;

import com.upskilling.core.repository.TarefaRepository;
import com.upskilling.core.useCase.ConcluirTarefaUseCase;
import com.upskilling.core.useCase.CriarTarefaUseCase;
import com.upskilling.core.useCase.ListarTarefasPendentesUseCase;
import com.upskilling.infra.db.ConnectionFactory;
import com.upskilling.infra.repository.TarefaH2Repository;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class App 
{
    public static void main( String[] args )
    {
        try (Connection conn = ConnectionFactory.getConnection();
             Statement stmt = conn.createStatement()) {
            String createTable = """
                CREATE TABLE IF NOT EXISTS tarefas (
                    id INT PRIMARY KEY,
                    descricao VARCHAR(255),
                    status VARCHAR(20)
                )
            """;
            stmt.execute(createTable);
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao inicializar banco de dados", e);
        }

        TarefaRepository tarefaRepository = new TarefaH2Repository();
        CriarTarefaUseCase criarTarefaUseCase = new CriarTarefaUseCase(tarefaRepository);
        ConcluirTarefaUseCase concluirTarefaUseCase = new ConcluirTarefaUseCase(tarefaRepository);
        ListarTarefasPendentesUseCase listarTarefasPendentesUseCase = new ListarTarefasPendentesUseCase(tarefaRepository);

        criarTarefaUseCase.executar("Ir no mercado fazer feira");
        criarTarefaUseCase.executar("Agendar médico");
        criarTarefaUseCase.executar("Comprar presente aniverário");
        criarTarefaUseCase.executar("Estudar para prova");

        listarTarefasPendentesUseCase.executar();

        concluirTarefaUseCase.executar(3);
        concluirTarefaUseCase.executar(2);

        listarTarefasPendentesUseCase.executar();
    }
}
