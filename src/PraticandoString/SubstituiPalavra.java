package PraticandoString;

import java.util.Scanner;

public class SubstituiPalavra {
    public static void main(String[] args) {
        Scanner palavra = new Scanner(System.in);
        System.out.println("Digite o texto: ");
        String frase = palavra.nextLine();

        System.out.println("digite a a palavra a ser subsituida:");
        String palavraAntiga = palavra.nextLine();

         if (!frase.contains(palavraAntiga)){
             System.out.println("palavra não encontrada");
             palavra.close();
             return;
         }
        System.out.println("digite a nova palavra: ");
        String novaPalavra = palavra.nextLine();

        String textoModificado = frase.replace(palavraAntiga, novaPalavra);
        System.out.println("texto modificado: " + textoModificado);

    }
}
