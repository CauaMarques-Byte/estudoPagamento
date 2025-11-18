public class SistemaBancario {

    public void processarPagamento(Pagamento pagamento){
        System.out.println("Pagamento está sendo processado");
        pagamento.efetuarPagamento();
        pagamento.confirmarPagamento();
    }
}
