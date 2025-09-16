package com.upskilling.core.useCase;

import com.upskilling.core.model.Lanche;
import com.upskilling.core.model.Pedido;
import com.upskilling.core.repository.PedidoRepository;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class CriarPedidoUseCaseTest {

    private static PedidoRepository repoMock;

    @BeforeAll
    static void setup() {
        repoMock = mock(PedidoRepository.class);
    }

    @Test
    void deveCriarPedidoComListaDeLanchesValida() {
        List<Lanche> lanches = Arrays.asList(
                new Lanche("X-Burger", 15.0, true),
                new Lanche("X-Salada", 12.0, true)
        );
        Pedido pedidoEsperado = new Pedido();
        lanches.forEach(pedidoEsperado::adicionarLanche);
        when(repoMock.salvarPedido(lanches, pedidoEsperado.calcularValorTotal(), Pedido.StatusPedido.ABERTO))
                .thenReturn(pedidoEsperado);

        CriarPedidoUseCase useCase = new CriarPedidoUseCase(repoMock);

        Pedido pedido = useCase.executar(lanches);

        assertNotNull(pedido);
        assertEquals(2, pedido.getListaLanches().size());
        assertEquals(27.0, pedido.calcularValorTotal());
        verify(repoMock).salvarPedido(lanches, 27.0, Pedido.StatusPedido.ABERTO);
    }
}