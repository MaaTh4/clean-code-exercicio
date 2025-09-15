package service;

import domain.Pedido;
import repository.PedidoRepository;
import java.util.List;

public class PedidoService {
    private final PedidoRepository repository;

    public PedidoService(PedidoRepository repository) {
        this.repository = repository;
    }

    public Pedido criarPedido(Pedido pedido) {
        return repository.salvar(pedido);
    }

    public Pedido atualizarStatus(String id, Pedido.Status novoStatus) {
        Pedido pedido = repository.buscarPorId(id)
                .orElseThrow(() -> new IllegalArgumentException("Pedido não encontrado"));
        return repository.salvar(pedido.withStatus(novoStatus));
    }

    public List<Pedido> listarPedidos() {
        return repository.listarTodos();
    }
}
