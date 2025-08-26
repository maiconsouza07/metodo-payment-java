public class Pix implements Pagamento {
    @Override
    public void processar(double valor) {
        System.out.printf("[Pix] Enviando chave PIX e solicitando R$ %.2f...%n", valor);
        String chave = "chave-pix-exemplo@banco.com";
        System.out.println("[Pix] Chave: " + chave);
        System.out.println("[Pix] Pagamento instantâneo confirmado ✅");
    }
}
