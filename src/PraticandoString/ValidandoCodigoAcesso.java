package PraticandoString;

import java.util.Scanner;
import java.util.regex.Pattern;

public class ValidandoCodigoAcesso {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("digite o codigo de validação");
        String codigo = scanner.nextLine();
        String regex = "^[A-Z]{3}-\\d{4}$";

        boolean valido = Pattern.matches(regex, codigo);

        if (valido){
            System.out.println("codigo valido");
        }else {
            System.out.println("codigo invalido");
        }
        scanner.close();
    }
}
