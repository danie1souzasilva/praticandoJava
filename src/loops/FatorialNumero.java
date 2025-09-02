package loops;

public class FatorialNumero {
    public static void main(String[] args) {
        int fatorial = 1;
        int num = 5;
        for (int i = 1; i <= num; i++) {
           fatorial *= i;
            System.out.println("fatorial * i = " + fatorial);
        }
        System.out.println(fatorial);

    }
}
