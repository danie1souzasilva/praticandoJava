package loops;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class contandoNumero {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Integer numeros;
        int positivo = 0;
        int negativo = 0;
        System.out.println("Digite um numero: ");
        numeros = scanner.nextInt();
        while (numeros != 0){
            System.out.println("digite um numero:");
            numeros = scanner.nextInt();
            if (numeros > 0){
                positivo ++ ;
            }else {
                negativo ++;
            }
        }
        System.out.println("quantidade de positivo:" + positivo);
        System.out.println("quantidade de negativo: " + negativo);
    }
}
