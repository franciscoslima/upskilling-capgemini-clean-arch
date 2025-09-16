package com.upskilling.core.useCase;

import com.upskilling.core.repository.TarefaRepository;

public class ConcluirTarefaUseCase {
    private TarefaRepository tarefaRepository;

    public ConcluirTarefaUseCase(TarefaRepository tarefaRepository) {
        this.tarefaRepository = tarefaRepository;
    }

    public void executar(int id) {
        tarefaRepository.concluirTarefa(id);
        System.out.println(String.format("## Tarefa ID #%s concluída com Sucesso ##", id));
    }
}
