package com.upskilling.core.repository;

import com.upskilling.core.model.Tarefa;
import com.upskilling.core.model.Tarefa.StatusEnum;

import java.util.List;

public interface TarefaRepository {
    void cadastrarTarefa(int id, String descricao, StatusEnum status);
    List<Tarefa> buscarTarefasPendentes();
    void concluirTarefa(int id);
}
