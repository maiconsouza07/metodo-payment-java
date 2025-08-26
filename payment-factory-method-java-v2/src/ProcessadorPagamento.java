public abstract class ProcessadorPagamento {

    // Factory Method
    protected abstract Pagamento criarPagamento();

    // Lógica comum a todos os pagamentos
    public void realizarPagamento(double valor) {
        if (valor <= 0) {
            throw new IllegalArgumentException("O valor deve ser maior que zero.");
        }
        String inicio = String.format("Iniciando fluxo de pagamento para R$ %.2f...", valor);
        System.out.println(inicio);
        Pagamento pagamento = criarPagamento();
        pagamento.processar(valor);
        System.out.println("Finalizando fluxo e registrando comprovante.");
        System.out.println();
    }
}
