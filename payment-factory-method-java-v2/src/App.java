public class App {
    private static void uso() {
        System.out.println("Uso:");
        System.out.println("  java App <cartao|boleto|pix> [valor]");
        System.out.println("Exemplos:");
        System.out.println("  java App pix 59.90");
        System.out.println("  java App cartao 120");
    }

    public static void main(String[] args) {
        if (args.length == 0) {
            uso();
            return;
        }

        String tipo = args[0].toLowerCase();
        double valor = 100.0;

        if (args.length >= 2) {
            try {
                valor = Double.parseDouble(args[1].replace(',', '.'));
            } catch (NumberFormatException e) {
                System.out.println("Valor inválido. Use números. Ex: 59.90");
                return;
            }
        }

        ProcessadorPagamento processador;

        switch (tipo) {
            case "cartao" -> processador = new ProcessadorCartao();
            case "boleto" -> processador = new ProcessadorBoleto();
            case "pix" -> processador = new ProcessadorPix();
            default -> {
                System.out.println("Tipo de pagamento inválido: " + tipo);
                uso();
                return;
            }
        }

        processador.realizarPagamento(valor);
    }
}
