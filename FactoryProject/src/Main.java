//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //Ex1: Pagamnento

        Pagamento pagamento1 = PagamentoFactory.criarPagamento("boleto");
        pagamento1.processar();

        Pagamento pagamento2 = PagamentoFactory.criarPagamento("pix");
        pagamento2.processar();

        Pagamento pagamento3 = PagamentoFactory.criarPagamento("cartao");
        pagamento3.processar();

        Cobrador agiota = new Cobrador(pagamento1);
        agiota.cobrar();

        // erro esperado
        //Pagamento pagamento4 = PagamentoFactory.criarPagamento("fiado");
        // pagamento4.processar();

        // Ex2: Animal
        Animal gato = AnimalFactory.novoAnimal("gato");
        gato.emitirSom();

        Animal cachorro = AnimalFactory.novoAnimal("cachorro");
        cachorro.emitirSom();

        Veterinario sofia = new Veterinario(gato);
        sofia.examinar();

        // erro
//        Animal passaro = AnimalFactory.novoAnimal("passaro");
//        passaro.emitirSom();

    }
}