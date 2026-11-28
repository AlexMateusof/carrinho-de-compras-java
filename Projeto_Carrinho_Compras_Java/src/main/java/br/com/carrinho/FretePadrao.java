package br.com.carrinho;

public class FretePadrao implements FreteStrategy {
    @Override public double calcular(double subtotal) {
        return subtotal >= 200.00 ? 0.0 : 18.00;
    }
}
