public class Pix implements Pagamento{

    @Override
    public void processarPagamento() {
        System.out.println("Pagamento via pix");
    }
}
