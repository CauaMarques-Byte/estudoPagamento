public class PagamentoBoleto extends Pagamento {

    public PagamentoBoleto(double valor) {
        super(valor);
    }

    @Override
    public void efetuarPagamento() {
        System.out.println("Boleto feito com sucesso");
    }
}
