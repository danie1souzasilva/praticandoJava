package IF;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Desafio {
    public static void main(String[] args) {
        int num;
        Scanner scanner;
        scanner = new Scanner(System.in);

        System.out.println("digite o numero");
        List<Integer>  par = new ArrayList<>();
        List<Integer> impar = new ArrayList<>();
        do {
            num = scanner.nextInt();
            if (num % 2 == 0) {
                par.add(num);
                System.out.println("lista de pares: " + par);
            } else {
                impar.add(num);
                System.out.println("lista de impares :" + impar);
            }
        }while (num !=0 );

        scanner.close();




    }
}
