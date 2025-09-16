package com.upskilling.core.repository;

import com.upskilling.core.model.Lanche;
import com.upskilling.core.model.Pedido;

import java.util.List;

public interface PedidoRepository {
    Pedido salvarPedido(List<Lanche> listaLanches, double valorTotal, Pedido.StatusPedido status);
    Pedido finalizarPedido(Pedido pedido);
}
