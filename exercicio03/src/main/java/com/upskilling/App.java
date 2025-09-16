package com.upskilling;

import com.upskilling.core.useCase.BuscarFilmePorTituloUseCase;
import com.upskilling.infra.db.ConnectionFactory;
import com.upskilling.infra.repository.FilmeH2Repository;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class App 
{
    public static void main( String[] args )
    {
        try (Connection conn = ConnectionFactory.getConnection();
             Statement st = conn.createStatement()) {

            st.execute("CREATE TABLE IF NOT EXISTS filmes (" +
                    "titulo VARCHAR(100), genero VARCHAR(100), ano INT)");

            st.execute("INSERT INTO filmes (titulo, genero, ano) VALUES " +
                    "('O Poderoso Chefão', 'Crime', 1972), " +
                    "('Forrest Gump', 'Drama', 1994), " +
                    "('Interestelar', 'Ficção Científica', 2014), " +
                    "('Matrix', 'Ficção Científica', 1999), " +
                    "('Toy Story', 'Animação', 1995)");

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao criar/popular tabela filmes", e);
        }

        BuscarFilmePorTituloUseCase buscarFilmePorTituloUseCase = new BuscarFilmePorTituloUseCase(new FilmeH2Repository());

        try {
            buscarFilmePorTituloUseCase.execute("Interestelar");
            buscarFilmePorTituloUseCase.execute("Bacurau");
        } catch (RuntimeException e) {
            System.out.println("ERRO: "+ e.getMessage());
        }
    }
}
