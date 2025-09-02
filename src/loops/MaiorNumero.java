package loops;

import java.util.Arrays;
import java.util.Optional;

public class MaiorNumero {
    public static void main(String[] args) {
        Integer[] num = {3, 7, 2, 9, 5};
        Arrays.sort(num);
        System.out.println(Arrays.asList(num));
        Optional<Integer> maior = Arrays.stream(num).max(Integer::compare);
        System.out.println(maior);
    }
}
