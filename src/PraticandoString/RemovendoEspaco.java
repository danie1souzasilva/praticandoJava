package PraticandoString;

import java.util.Scanner;

public class RemovendoEspaco {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("digite o nome: ");
        String nome = scanner.next().trim();
        System.out.println("nome sem espaço: " + nome);

        scanner.close();

    }
}
