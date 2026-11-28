package br.com.carrinho;

public interface Desconto {
    double aplicar(double subtotal);
    String getDescricao();
}
