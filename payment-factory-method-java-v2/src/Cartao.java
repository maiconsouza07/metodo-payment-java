public class Cartao implements Pagamento {
    @Override
    public void processar(double valor) {
        System.out.printf("[Cartão] Processando pagamento de R$ %.2f em 1x...%n", valor);
        // Simule uma taxa do cartão
        double taxa = valor * 0.035;
        System.out.printf("[Cartão] Taxa: R$ %.2f | Total cobrado: R$ %.2f%n", taxa, valor + taxa);
    }
}
