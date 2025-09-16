package com.upskilling.core.repository;

import com.upskilling.core.model.Filme;

public interface FilmeRepository {
    Filme buscarFilmePorTitulo(String titulo);
}
