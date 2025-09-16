package com.upskilling.core.model;

public class Tarefa {
    private static int counter = 1;

    private int id;
    private String descricao;
    private StatusEnum status;

    public Tarefa(String descricao) {
        this.id = counter++;
        this.descricao = descricao;
        this.status = StatusEnum.PENDENTE;
    }

    public Tarefa(int id, String descricao, StatusEnum status) {
        this.id = id;
        this.descricao = descricao;
        this.status = status;
    }

    public void concluirTarefa(Tarefa tarefa) {
        if(tarefa.status.equals(StatusEnum.CONCLUIDA))
            throw new RuntimeException("Tarefa já concluída");

        tarefa.status = StatusEnum.CONCLUIDA;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public StatusEnum getStatus() {
        return status;
    }

    public void setStatus(StatusEnum status) {
        this.status = status;
    }

    public static enum StatusEnum {
        PENDENTE,
        CONCLUIDA
    }

    @Override
    public String toString() {
        return "Tarefa: " + descricao + " | ID: #" + id +" | Status: " + status;
    }
}
