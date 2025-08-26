# Factory Method de Pagamentos (Java)

Exercício resolvido com **Factory Method** para processar `Cartão`, `Boleto` e `Pix`.

## Rodando no VS Code

1. Instale a extensão **Extension Pack for Java**.
2. Abra esta pasta no VS Code.
3. Rode pelo terminal:

```bash
# Compilar
javac -d out src/*.java

# Executar (escolha o tipo e valor)
java -cp out App pix 59.90
java -cp out App cartao 120
java -cp out App boleto 80
```

Ou use o **Run** do VS Code no arquivo `App.java` e configure os argumentos.

## O que tem aqui

- `Pagamento` (interface) com `processar(double valor)`.
- Concretas: `Cartao`, `Boleto`, `Pix`.
- Criador abstrato: `ProcessadorPagamento` com `criarPagamento()` (Factory Method) e `realizarPagamento(double)`.
- Criadores concretos: `ProcessadorCartao`, `ProcessadorBoleto`, `ProcessadorPix`.
- `App` lê `args[0]` para o tipo e `args[1]` para o valor (opcional).

## Exemplo de saída

```
Iniciando fluxo de pagamento para R$ 59,90...
[Pix] Enviando chave PIX e solicitando R$ 59,90...
[Pix] Chave: chave-pix-exemplo@banco.com
[Pix] Pagamento instantâneo confirmado ✅
Finalizando fluxo e registrando comprovante.
```
