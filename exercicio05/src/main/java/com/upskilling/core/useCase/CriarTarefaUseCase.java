package com.upskilling.core.useCase;

import com.upskilling.core.model.Tarefa;
import com.upskilling.core.repository.TarefaRepository;

public class CriarTarefaUseCase {
    private TarefaRepository tarefaRepository;

    public CriarTarefaUseCase(TarefaRepository tarefaRepository) {
        this.tarefaRepository = tarefaRepository;
    }

    public void executar(String descricao) {
        if (descricao == null || descricao.trim().isEmpty()) {
            throw new RuntimeException("Descrição inválida. A tarefa não foi cadastrada.");
        }
        Tarefa tarefa = new Tarefa(descricao);
        tarefaRepository.cadastrarTarefa(tarefa.getId(), tarefa.getDescricao(), tarefa.getStatus());
        System.out.println("Tarefa cadastrada: " + tarefa);
    }
}
