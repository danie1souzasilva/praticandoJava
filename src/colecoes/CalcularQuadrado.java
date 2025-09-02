package colecoes;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class CalcularQuadrado {
    public static void main(String[] args) {
        List<Integer> num = new ArrayList<>();
        num.add(4);
        num.add(5);
        num.add(6);
        num.add(7);
        num.add(8);
        System.out.println(num);
        List<Integer> quadrado = num.stream().map(n -> n * n).collect(Collectors.toList());
        System.out.println(quadrado);
    }
}
