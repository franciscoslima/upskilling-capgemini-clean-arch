package com.upskilling.core.repository;

import com.upskilling.core.model.Quarto;
import com.upskilling.core.model.Quarto.StatusEnum;

import java.util.List;

public interface QuartoRepository {
    void cadastrarQuarto(int numero, String tipo, StatusEnum status);
    List<Quarto> buscarQuartos();
    void reservarQuarto(int numeroDoQuarto);
}
