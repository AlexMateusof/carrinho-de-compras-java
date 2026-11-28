package br.com.carrinho;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Carrinho {
    private final List<ItemCarrinho> itens = new ArrayList<>();
    private FreteStrategy freteStrategy;
    private Desconto desconto;

    public Carrinho(FreteStrategy freteStrategy) {
        if (freteStrategy == null) throw new IllegalArgumentException("Estratégia de frete obrigatória");
        this.freteStrategy = freteStrategy;
    }
    public void adicionarProduto(Produto produto, int quantidade) {
        for (ItemCarrinho item : itens) {
            if (item.getProduto().getNome().equalsIgnoreCase(produto.getNome())) {
                item.adicionar(quantidade);
                return;
            }
        }
        itens.add(new ItemCarrinho(produto, quantidade));
    }
    public void trocarFrete(FreteStrategy freteStrategy) {
        if (freteStrategy == null) throw new IllegalArgumentException("Estratégia obrigatória");
        this.freteStrategy = freteStrategy;
    }
    public void aplicarDesconto(Desconto desconto) { this.desconto = desconto; }
    public List<ItemCarrinho> getItens() { return Collections.unmodifiableList(itens); }
    public double calcularSubtotal() {
        return itens.stream().mapToDouble(ItemCarrinho::getSubtotal).sum();
    }
    public double calcularDesconto() {
        return desconto == null ? 0.0 : desconto.aplicar(calcularSubtotal());
    }
    public double calcularFrete() { return freteStrategy.calcular(calcularSubtotal()); }
    public double calcularTotal() {
        return Math.max(0.0, calcularSubtotal() - calcularDesconto()) + calcularFrete();
    }
    public String getDescricaoDesconto() { return desconto == null ? "Nenhum" : desconto.getDescricao(); }
}
