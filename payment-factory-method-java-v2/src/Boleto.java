public class Boleto implements Pagamento {
    @Override
    public void processar(double valor) {
        System.out.printf("[Boleto] Gerando boleto no valor de R$ %.2f...%n", valor);
        String codigo = "34191.79001 01043.510047 91020.150008 1 123400000" + (int)Math.round(valor);
        System.out.println("[Boleto] Código de barras: " + codigo);
        System.out.println("[Boleto] Pagamento compensará em até 2 dias úteis.");
    }
}
