package loops;

import java.util.Scanner;

public class NomeValido {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String nome;
        System.out.println("Digite seu nome ");
        nome = scanner.nextLine();
        while (nome.length() < 3){
            System.out.println("nome invalido");
            System.out.println("digite novamente");
            nome = scanner.nextLine();
        }
        System.out.println("nome cadastrado com sucesso: " + nome);
    }
}
