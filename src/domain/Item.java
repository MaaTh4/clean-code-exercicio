package domain;

import java.math.BigDecimal;
import java.util.Objects;

public final class Item {
    private final String sku;
    private final int quantidade;
    private final BigDecimal precoUnitario;

    public Item(String sku, int quantidade, BigDecimal precoUnitario) {
        this.sku = Objects.requireNonNull(sku, "SKU não pode ser nulo");
        if (sku.isBlank()) throw new IllegalArgumentException("SKU não pode ser vazio");

        if (quantidade <= 0)
            throw new IllegalArgumentException("Quantidade deve ser positiva");

        if (precoUnitario == null || precoUnitario.compareTo(BigDecimal.ZERO) < 0)
            throw new IllegalArgumentException("Preço unitário deve ser >= 0");

        this.quantidade = quantidade;
        this.precoUnitario = precoUnitario;
    }

    public String getSku() { return sku; }
    public int getQuantidade() { return quantidade; }
    public BigDecimal getPrecoUnitario() { return precoUnitario; }

    public BigDecimal calcularSubtotal() {
        return precoUnitario.multiply(BigDecimal.valueOf(quantidade));
    }

    public Item atualizarQuantidade(int novaQuantidade) {
        return new Item(this.sku, novaQuantidade, this.precoUnitario);
    }

    public Item atualizarPreco(BigDecimal novoPreco) {
        return new Item(this.sku, this.quantidade, novoPreco);
    }

    @Override
    public String toString() {
        return "Item{" +
                "sku='" + sku + '\'' +
                ", quantidade=" + quantidade +
                ", precoUnitario=" + precoUnitario +
                '}';
    }
}
