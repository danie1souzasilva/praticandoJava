package PraticandoString;

import java.util.Scanner;

public class ExtraindoHashtag {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("digite o texto");
        String texto = scanner.nextLine();
        if (texto.contains("#")){
            String[] palavras = texto.split("\\s+");

            for (String palavra : palavras){
                if (palavra.contains("#")){
                    System.out.println(palavra);
                }
            }
            System.out.println();
            String rescrita  = texto.replace("#", " ");
            System.out.println(rescrita.trim());
        }else {
            System.out.println("o texto não contém #");
        }

    }
}
