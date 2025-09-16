package com.upskilling.core.useCase;

import com.upskilling.core.model.Tarefa;
import com.upskilling.core.repository.TarefaRepository;

import java.util.List;

public class ListarTarefasPendentesUseCase {
    private TarefaRepository tarefaRepository;

    public ListarTarefasPendentesUseCase(TarefaRepository tarefaRepository) {
        this.tarefaRepository = tarefaRepository;
    }

    public void executar() {
        List<Tarefa> tarefas = tarefaRepository.buscarTarefasPendentes();
        System.out.println("## Lista de Tarefas Pendentes ##");
        tarefas.forEach(System.out::println);
    }
}
