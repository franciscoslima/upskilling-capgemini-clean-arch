package com.upskilling.core.model;

public class Lanche {
    private int id;
    private String nome;
    private double preco;
    private boolean dispobilidade;

    public Lanche(String nome, double preco, boolean dispobilidade) {
        this.nome = nome;
        this.preco = preco;
        this.dispobilidade = dispobilidade;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public boolean isDispobilidade() {
        return dispobilidade;
    }

    public void setDispobilidade(boolean dispobilidade) {
        this.dispobilidade = dispobilidade;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    @Override
    public String toString() {
        return nome + " | Preco: " + preco + " | Disponibilidade: " + dispobilidade;
    }
}
