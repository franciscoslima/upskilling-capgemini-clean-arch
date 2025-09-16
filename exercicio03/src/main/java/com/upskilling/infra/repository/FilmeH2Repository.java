package com.upskilling.infra.repository;

import com.upskilling.core.model.Filme;
import com.upskilling.core.repository.FilmeRepository;
import com.upskilling.infra.db.ConnectionFactory;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;


public class FilmeH2Repository implements FilmeRepository {

    @Override
    public Filme buscarFilmePorTitulo(String titulo) {
        String sql = "SELECT titulo, genero, ano FROM filmes WHERE titulo = ?";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, titulo);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    String tituloFilme = rs.getString("titulo");
                    String genero = rs.getString("genero");
                    int ano = rs.getInt("ano");

                    return new Filme(tituloFilme, genero, ano);
                } else {
                    throw new RuntimeException(String.format("Filme com título '%s' não encontrado na base de dados.", titulo));
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar filme por título", e);
        }
    }

}

