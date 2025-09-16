package com.upskilling.core.useCase;

import com.upskilling.core.model.Lanche;
import com.upskilling.core.model.Pedido;
import com.upskilling.core.repository.PedidoRepository;

import java.util.List;

public class CriarPedidoUseCase {
    private PedidoRepository pedidoRepository;

    public CriarPedidoUseCase(PedidoRepository pedidoRepository) {
        this.pedidoRepository = pedidoRepository;
    }

    public Pedido executar(List<Lanche> listaLanches) {
        Pedido pedido = new Pedido();
        listaLanches.forEach(pedido::adicionarLanche);
        Pedido pedidoSalvo = pedidoRepository.salvarPedido(listaLanches, pedido.calcularValorTotal(), Pedido.StatusPedido.ABERTO);
        return pedidoSalvo;
    }
}
