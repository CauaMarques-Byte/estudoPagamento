//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        SistemaBancario sistema = new SistemaBancario();

        PagamentoPix pix = new PagamentoPix(200.00);
        PagamentoCartao cartao = new PagamentoCartao(400.00);
        PagamentoBoleto boleto = new PagamentoBoleto(1000.00);

        sistema.processarPagamento(pix);
        System.out.println();
        sistema.processarPagamento(cartao);
        System.out.println();
        sistema.processarPagamento(boleto);
    }
}