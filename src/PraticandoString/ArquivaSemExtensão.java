package PraticandoString;

import java.util.Scanner;

public class ArquivaSemExtensão {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("digite o nome do arquivo");
        String arquivo = scanner.nextLine();

        int atePonto = arquivo.lastIndexOf(".");
        if (atePonto != -1){
            String arquivoSemExtensao = arquivo.substring(0, atePonto);
            System.out.println("nome arquivo sem extensão: " + arquivoSemExtensao);
        }else {
            System.out.println("o arquivo não possui extensão");
        }
    }
}
