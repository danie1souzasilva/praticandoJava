package praticandoOO;

public class ContaTeste {
    public static void main(String[] args) {
        Conta conta = new Conta();
        conta.saldo = 2590.00;
        conta.exibirSaldo();
        conta.zerarSaldo();
        conta.exibirSaldo();

    }
}
