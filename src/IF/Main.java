package IF;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("Hello and welcome!");
        double valorDouble = 19.5;
        Integer valorInt = (int) valorDouble;
        System.out.println("o valor convertido é: " + valorInt);

        //arredonda pra cima
        System.out.println(Math.ceil(valorDouble));

        //arredonda pra baixo
        System.out.println(Math.floor(valorDouble));


        //média
        double nota1 = 7.5;
        double nota2 = 8.0;
        double nota3 = 9.0;

        double soma  = nota1 + nota2 + nota3 ;
        double media = soma/3;
        System.out.println("a media é : " + media);

        //convertendo de celcius pra fahrenheit
        int celcius = 20;
        double fahrenheit = (celcius * 9/5) + 32 ;
        System.out.println("convertendo para fahrenheit: " + fahrenheit);



        String ficcao = String.valueOf('F');
        String naoFiccao = String.valueOf('N');
        String tecnologia = String.valueOf('T');
        String historia = String.valueOf('H');
        String categoria = ficcao;
        System.out.println(categoria);







    }
}