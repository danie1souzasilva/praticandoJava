package PraticandoString;

import java.util.Scanner;
import java.util.regex.Pattern;

public class ValidandoCpf {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("digite o cpf");
        String cpf = scanner.nextLine();
        String regex = "\\d{3}\\.\\d{3}\\.\\d{3}-\\d{2}";

        boolean validando = Pattern.matches(regex, cpf);

        if (validando){
            System.out.println("CPF valido");
        }else {
            System.out.println("CPF invalido");
        }

    }
}
