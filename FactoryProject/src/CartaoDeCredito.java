public class CartaoDeCredito implements Pagamento{
    @Override
    public void processar() {
        System.out.println("Pagando com Cartão de crédito");
    }
}
