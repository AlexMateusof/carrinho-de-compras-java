package br.com.carrinho;

public class DescontoPercentual implements Desconto {
    private final double percentual;
    public DescontoPercentual(double percentual) {
        if (percentual < 0 || percentual > 100) throw new IllegalArgumentException("Percentual inválido");
        this.percentual = percentual;
    }
    @Override public double aplicar(double subtotal) { return subtotal * percentual / 100.0; }
    @Override public String getDescricao() { return percentual + "% de desconto"; }
}
