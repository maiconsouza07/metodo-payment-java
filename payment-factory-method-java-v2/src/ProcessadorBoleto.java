public class ProcessadorBoleto extends ProcessadorPagamento {
    @Override
    protected Pagamento criarPagamento() {
        return new Boleto();
    }
}
