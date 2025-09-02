package IF;

import java.util.Scanner;

public class Desconto {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite o valor da compra: ");
        Double valorCompra = scanner.nextDouble();

        if (valorCompra >= 100){
            valorCompra = valorCompra - valorCompra/10;
            System.out.println("desconto de 10% aplicado.");
            System.out.println("Novo valor " +valorCompra);
        }
        scanner.close();

    }
}
