public class Cobrador {
    private final Pagamento pagamento;

    public Cobrador(Pagamento pagamento){
        this.pagamento = pagamento;
    }

    public void cobrar(){
        pagamento.processar();
    }

}
