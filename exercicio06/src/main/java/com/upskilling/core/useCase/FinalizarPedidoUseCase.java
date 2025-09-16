package com.upskilling.core.useCase;

import com.upskilling.core.model.Pedido;
import com.upskilling.core.repository.PedidoRepository;

public class FinalizarPedidoUseCase {
    private PedidoRepository pedidoRepository;

    public FinalizarPedidoUseCase(PedidoRepository pedidoRepository) {
        this.pedidoRepository = pedidoRepository;
    }

    public Pedido executar(Pedido pedido) {
        return pedidoRepository.finalizarPedido(pedido);
    }
}
