public class PagamentoFactory {

    public static Pagamento criarPagamento(String tipo) {
        if (tipo.equalsIgnoreCase("boleto")) {
            return new Boleto();
        } else if (tipo.equalsIgnoreCase("pix")) {
            return new Pix();
        } else if (tipo.equalsIgnoreCase("cartao")) {
            return new CartaoDeCredito();
        } else {
            throw new IllegalArgumentException("Tipo de pagamento inválido: " + tipo);
        }
    }

}
