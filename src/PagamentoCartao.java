public class PagamentoCartao extends Pagamento {

    public PagamentoCartao(double valor){
        super(valor);
    }

    @Override
    public void efetuarPagamento(){
        System.out.println("Insira ou aproxime o cartao");
    }
}
