public class PagamentoPix extends Pagamento{

    public PagamentoPix(double valor) {
        super(valor);
    }

    @Override
    public void efetuarPagamento(){
        System.out.println("Leia o QRcode");
    }
}
