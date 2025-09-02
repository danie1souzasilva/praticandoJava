package IF;

import java.util.Scanner;

public class PodeSerTriangulo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("digite o primeiro lado:");
        int lado1 = scanner.nextInt();
        System.out.println("digite o segundo lado:");
        int lado2 = scanner.nextInt();
        System.out.println("agora, digite o lado 3:");
        int lado3 = scanner.nextInt();

        if ((lado1 + lado2) > lado3 && (lado2 + lado3) > lado1 && (lado1 + lado3) > lado2){
            System.out.println("os lados podem formar um triângulo.");
        }
        scanner.close();
    }
}
