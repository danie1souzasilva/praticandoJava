package praticandoOO;

public class Conta {
    Double saldo ;

    public void zerarSaldo(){
        saldo -= saldo;
    }
    public void exibirSaldo(){
        System.out.printf("o saldo atual é: %.2f \n", saldo);
    }
}
