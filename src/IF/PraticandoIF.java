package IF;

public class PraticandoIF {
    public static void main(String[] args) {
        int numero = 5;

        if (numero % 2 == 0){
            System.out.println(" o numero é par");
        }else {
            System.out.println("é impar");
        }
        double nota1 = 3.0;
        double nota2 = 7.0;
        double media = (nota1 + nota2)/2;

        if (media > 7.0){
            System.out.println("APROVADO!!!!");
        } else if (media > 5.0 && media <= 6.9) {
            System.out.println("RECUPERAÇÃO!!!");
        }else {
            System.out.println("REPROVADO!!!");
        }

        int senha = 12345;
        int tentativa = 12453;
        if (senha == tentativa){
            System.out.println("acesso permitido!");
        }else {
            System.out.println("PÁ!!! acesso negado");
        }


    }
}
