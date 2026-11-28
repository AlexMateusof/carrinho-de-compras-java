package br.com.carrinho;

public class FreteExpresso implements FreteStrategy {
    @Override public double calcular(double subtotal) {
        return subtotal >= 300.00 ? 12.00 : 28.00;
    }
}
