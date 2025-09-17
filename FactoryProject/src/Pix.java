public class Pix implements Pagamento{
    @Override
    public void processar() {
        System.out.println("Pagando com pix");
    }
}
