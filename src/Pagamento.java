public abstract class Pagamento {
    protected double valor;

    public Pagamento(double valor){
        this.valor = valor;
    }
    public abstract void efetuarPagamento();

    public void confirmarPagamento(){
        System.out.println("Pagamento concluido com sucesso! ");
    }
}
