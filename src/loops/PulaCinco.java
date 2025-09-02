package loops;

public class PulaCinco {
    public static void main(String[] args) {
        int num = 0;
        for (int i = 0; i < 20; i++) {
            num ++;
            if (num % 5 != 0 || num % 2 ==0){
                System.out.println(num);
            }
        }
    }
}
