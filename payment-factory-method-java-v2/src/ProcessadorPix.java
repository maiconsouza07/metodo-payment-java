public class ProcessadorPix extends ProcessadorPagamento {
    @Override
    protected Pagamento criarPagamento() {
        return new Pix();
    }
}
