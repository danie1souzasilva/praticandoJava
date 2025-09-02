package IF;

import java.util.Scanner;

public class PodeDoarSangue {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("digite seu peso:");
        int peso = scanner.nextInt();
        System.out.println("agora digite sua idade:");
        int idade = scanner.nextInt();

        if (peso > 50 && idade > 18 && idade < 65){
            System.out.println("Doador compativel.");
        }else {
            System.out.println("não pode doar");
            System.out.println("Motivo: deve ser maior de 18 e menor que 65");
        }
        scanner.close();

    }


}
