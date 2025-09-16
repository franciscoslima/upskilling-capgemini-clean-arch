package com.upskilling.core.model;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Pedido {
    private int id;
    private List<Lanche> listaLanches;
    private double valorTotal = 0;
    private StatusPedido status;

    public Pedido() {
        this.listaLanches = new ArrayList<>();
        this.status = StatusPedido.ABERTO;
    }

    public void finalizarPedido() {
        status = StatusPedido.FINALIZADO;
    }

    public double calcularValorTotal() {
        valorTotal = listaLanches.stream().mapToDouble(Lanche::getPreco).sum();
        return valorTotal;
    }

    public void adicionarLanche(Lanche lanche) {
        if (!lanche.isDispobilidade()) throw new RuntimeException("Tentativa de incluir lanche indisponível no pedido");
        if (this.status.equals(StatusPedido.FINALIZADO)) throw new RuntimeException("Tentativa de incluir lanche em pedido já finalizado");
        listaLanches.add(lanche);
        valorTotal += lanche.getPreco();
    }

    public List<Lanche> getListaLanches() {
        return listaLanches;
    }

    public double getValorTotal() {
        return valorTotal;
    }

    public StatusPedido getStatus() {
        return status;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public static enum StatusPedido {
        ABERTO,
        FINALIZADO
    }

    @Override
    public String toString() {
        String lanchesStr = listaLanches.stream()
                .map(l -> l.getNome() + " (R$" + String.format("%.2f", l.getPreco()) + ")")
                .collect(Collectors.joining(", "));

        return String.format(
                "Pedido: ID #%d | Status = %s | Valor Total = R$ %.2f | Lanches = %s",
                id,
                status,
                valorTotal,
                lanchesStr
        );
    }
}
