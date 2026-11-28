package br.com.carrinho;

public class Main {
    public static void main(String[] args) {
        Produto teclado = new Produto("Teclado", 120.00);
        Produto mouse = new Produto("Mouse", 80.00);

        Carrinho carrinho = new Carrinho(new FretePadrao());
        carrinho.adicionarProduto(teclado, 1);
        carrinho.adicionarProduto(mouse, 1);

        // A fábrica instancia o tipo de desconto solicitado.
        Desconto cupom = DescontoFactory.criar(DescontoFactory.Tipo.PERCENTUAL, 10);
        carrinho.aplicarDesconto(cupom);

        System.out.println("=== RESUMO DO CARRINHO ===");
        for (ItemCarrinho item : carrinho.getItens()) {
            System.out.printf("%s x%d = R$ %.2f%n",
                    item.getProduto().getNome(), item.getQuantidade(), item.getSubtotal());
        }
        System.out.printf("Subtotal: R$ %.2f%n", carrinho.calcularSubtotal());
        System.out.printf("Cupom: %s | Desconto: R$ %.2f%n",
                carrinho.getDescricaoDesconto(), carrinho.calcularDesconto());
        System.out.printf("Frete padrão: R$ %.2f%n", carrinho.calcularFrete());
        System.out.printf("Total: R$ %.2f%n", carrinho.calcularTotal());

        // Troca de estratégia em tempo de execução, sem alterar Carrinho.
        carrinho.trocarFrete(new FreteExpresso());
        System.out.printf("Total com frete expresso: R$ %.2f%n", carrinho.calcularTotal());
    }
}
