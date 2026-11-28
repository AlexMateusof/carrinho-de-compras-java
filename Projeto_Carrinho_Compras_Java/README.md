# Módulo de Carrinho de Compras (Java)

Prova de conceito acadêmica com Strategy (frete) e Factory Method (criação de descontos).

## Requisitos
- JDK 17 ou superior
- Maven 3.8+ (opcional; também é possível compilar com `javac`)

## Executar
Na raiz do projeto:
```bash
mvn package
java -cp target/classes br.com.carrinho.Main
```
Sem Maven:
```bash
javac -d out $(find src/main/java -name "*.java")
java -cp out br.com.carrinho.Main
```

## Padrões
- **Strategy:** `FreteStrategy`, `FretePadrao`, `FreteExpresso`; `Carrinho` recebe a estratégia e calcula o frete sem conhecer a regra concreta.
- **Factory Method (simplificado):** `DescontoFactory` cria a implementação de `Desconto` adequada ao tipo de cupom (`PERCENTUAL` ou `FIXO`).

O projeto é uma prova de conceito em console. Não possui banco de dados, autenticação, pagamento real ou integração com transportadoras.
