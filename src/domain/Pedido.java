package domain;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public final class Pedido extends EntidadeBase {
    public enum Status { PENDENTE, PROCESSADO, CANCELADO }

    private final List<Item> itens;
    private final BigDecimal frete;
    private final BigDecimal desconto;
    private final Status status;

    public Pedido(String id, LocalDateTime criadoEm, List<Item> itens,
                  BigDecimal frete, BigDecimal desconto, Status status) {
        super(id, criadoEm);
        this.itens = Collections.unmodifiableList(List.copyOf(itens));
        this.frete = frete == null ? BigDecimal.ZERO : frete;
        this.desconto = desconto == null ? BigDecimal.ZERO : desconto;
        this.status = Objects.requireNonNull(status);
    }

    public List<Item> getItens() { return itens; }
    public BigDecimal getFrete() { return frete; }
    public BigDecimal getDesconto() { return desconto; }
    public Status getStatus() { return status; }

    public BigDecimal calcularTotal() {
        BigDecimal soma = itens.stream()
                .map(Item::calcularSubtotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        soma = soma.add(frete).subtract(desconto);
        return soma.compareTo(BigDecimal.ZERO) < 0 ? BigDecimal.ZERO : soma;
    }

    public Pedido withStatus(Status novoStatus) {
        return new Pedido(this.id, this.criadoEm, this.itens, this.frete, this.desconto, novoStatus);
    }

    public Pedido adicionarItem(Item novoItem) {
        var novaLista = new java.util.ArrayList<>(this.itens);
        novaLista.add(novoItem);
        return new Pedido(this.id, this.criadoEm, novaLista, this.frete, this.desconto, this.status);
    }
}
