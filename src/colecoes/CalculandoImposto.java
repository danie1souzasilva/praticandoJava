package colecoes;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class CalculandoImposto {
    public static void main(String[] args) {
        List<Double> precoProduto = List.of(29.99, 85.85, 75.89, 99.99);
        List<Double> umDouble = Collections
                .singletonList
                        (precoProduto
                                .stream()
                                .reduce(0.00, (a, b) -> a + b));
        System.out.println(umDouble);
        List<Double> imposto = umDouble.stream().map(i -> i * 0.08).collect(Collectors.toList());
        System.out.println(imposto);
        List<Double> valorComImposto =
                Collections.singletonList(IntStream
                        .range(0, umDouble.size())
                        .mapToDouble(i -> umDouble.get(0) + imposto.get(0)).sum());
        System.out.println(valorComImposto);



    }
}
