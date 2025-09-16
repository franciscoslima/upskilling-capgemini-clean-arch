package com.upskilling.core.useCase;

import com.upskilling.core.model.Tarefa;
import com.upskilling.core.repository.TarefaRepository;

public class CriarTarefaUseCase {
    private TarefaRepository tarefaRepository;

    public CriarTarefaUseCase(TarefaRepository tarefaRepository) {
        this.tarefaRepository = tarefaRepository;
    }

    public void executar(String descricao) {
        Tarefa tarefa = new Tarefa(descricao);
        tarefaRepository.cadastrarTarefa(tarefa.getId(), tarefa.getDescricao(), tarefa.getStatus());
        System.out.println("Tarefa cadastrada: " + tarefa);
    }
}
