package com.upskilling;

import com.upskilling.core.repository.QuartoRepository;
import com.upskilling.core.useCase.CadastrarQuartoUseCase;
import com.upskilling.core.useCase.ListarQuartosUseCase;
import com.upskilling.core.useCase.ReservarQuartoUseCase;
import com.upskilling.infra.db.ConnectionFactory;
import com.upskilling.infra.repository.QuartoH2Repository;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class App
{
    public static void main( String[] args )
    {
        try (Connection conn = ConnectionFactory.getConnection();
             Statement st = conn.createStatement()) {

            st.execute("CREATE TABLE IF NOT EXISTS quartos (" +
                    "numero INT PRIMARY KEY, " +
                    "tipo VARCHAR(50), " +
                    "status VARCHAR(20))");

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao inicializar tabela quartos", e);
        }

        QuartoRepository quartoH2Repository = new QuartoH2Repository();
        CadastrarQuartoUseCase cadastrarQuartoUseCase = new CadastrarQuartoUseCase(quartoH2Repository);
        ReservarQuartoUseCase reservarQuartoUseCase = new ReservarQuartoUseCase(quartoH2Repository);
        ListarQuartosUseCase listarQuartosUseCase = new ListarQuartosUseCase(quartoH2Repository);

        cadastrarQuartoUseCase.executar(1, "Suíte Master");
        cadastrarQuartoUseCase.executar(2, "Suíte Standard");
        cadastrarQuartoUseCase.executar(3, "Suíte Premium");

        listarQuartosUseCase.executar();

        reservarQuartoUseCase.executar(1);
        reservarQuartoUseCase.executar(3);

        listarQuartosUseCase.executar();
    }
}
