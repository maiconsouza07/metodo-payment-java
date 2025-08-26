public class ProcessadorCartao extends ProcessadorPagamento {
    @Override
    protected Pagamento criarPagamento() {
        return new Cartao();
    }
}
