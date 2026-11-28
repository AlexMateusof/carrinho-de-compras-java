package br.com.carrinho;

public class ItemCarrinho {
    private final Produto produto;
    private int quantidade;

    public ItemCarrinho(Produto produto, int quantidade) {
        if (produto == null) throw new IllegalArgumentException("Produto obrigatório");
        if (quantidade <= 0) throw new IllegalArgumentException("Quantidade deve ser positiva");
        this.produto = produto;
        this.quantidade = quantidade;
    }
    public Produto getProduto() { return produto; }
    public int getQuantidade() { return quantidade; }
    public void adicionar(int quantidade) {
        if (quantidade <= 0) throw new IllegalArgumentException("Quantidade deve ser positiva");
        this.quantidade += quantidade;
    }
    public double getSubtotal() { return produto.getPreco() * quantidade; }
}
