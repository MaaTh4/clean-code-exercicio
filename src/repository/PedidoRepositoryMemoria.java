package repository;

import domain.Pedido;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class PedidoRepositoryMemoria implements PedidoRepository {
    private final Map<String, Pedido> banco = new ConcurrentHashMap<>();

    @Override
    public Pedido salvar(Pedido pedido) {
        banco.put(pedido.getId(), pedido);
        return pedido;
    }

    @Override
    public Optional<Pedido> buscarPorId(String id) {
        return Optional.ofNullable(banco.get(id));
    }

    @Override
    public List<Pedido> listarTodos() {
        return List.copyOf(banco.values());
    }

    @Override
    public void remover(String id) {
        banco.remove(id);
    }
}
