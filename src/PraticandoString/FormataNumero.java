package PraticandoString;

import java.util.Scanner;

public class FormataNumero {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("digite o valor: ");
        Double valor = scanner.nextDouble();
        String formatado = String.format("R$ %.2f",valor);
        System.out.println(formatado);
    }
}
