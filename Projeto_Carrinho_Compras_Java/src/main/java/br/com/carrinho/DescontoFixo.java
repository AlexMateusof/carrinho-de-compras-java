package br.com.carrinho;

public class DescontoFixo implements Desconto {
    private final double valor;
    public DescontoFixo(double valor) {
        if (valor < 0) throw new IllegalArgumentException("Valor inválido");
        this.valor = valor;
    }
    @Override public double aplicar(double subtotal) { return Math.min(valor, subtotal); }
    @Override public String getDescricao() { return "R$ " + String.format("%.2f", valor) + " de desconto"; }
}
