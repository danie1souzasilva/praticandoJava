package loops;

import java.util.Scanner;

public class TentativaSenha {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int senha = 1234;
        int numTentativa = 1;
        System.out.println("Digite sua senha: ");
        int numDigitado = scanner.nextInt();

        while (senha != numDigitado && numTentativa < 3){
            System.out.println("tente novamente ");
            numTentativa ++;
            scanner.nextInt();
        }
    }
}
