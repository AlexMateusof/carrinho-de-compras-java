package br.com.carrinho;

public class DescontoFactory {
    public enum Tipo { PERCENTUAL, FIXO }

    // Factory Method: centraliza a criação do objeto de desconto.
    public static Desconto criar(Tipo tipo, double valor) {
        return switch (tipo) {
            case PERCENTUAL -> new DescontoPercentual(valor);
            case FIXO -> new DescontoFixo(valor);
        };
    }
}
