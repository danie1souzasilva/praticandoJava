package PraticandoString;

import java.util.Scanner;
import java.util.regex.Pattern;

public class ValidarSenha {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("digite a senha:" );
        String senha = scanner.nextLine();
        String regex = "(?=.*[A-Z])(?=.*[a-z])(?=.*\\d)(?=.*[^\\w]).{8,}$";
        boolean validacao = Pattern.matches(regex, senha);
        if (validacao) {
            System.out.println("senha valida");
        }else {
            System.out.println("senha invalida");
        }
    }
}
