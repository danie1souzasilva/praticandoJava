package PraticandoString;

import java.util.Scanner;

public class ContemPalavra {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("digite o texto");
        String texto = scanner.nextLine();
        System.out.println("digite a palavra qu procura");
        String palavra = scanner.nextLine();
        if (texto.contains(palavra)){
            System.out.println("a palavra " + palavra + "esta presente no texto");
        }else {
            System.out.println("o texto não contém esta palavra");
        }
    }
}
