package colecoes;

import java.util.ArrayList;
import java.util.List;

public class CalculandoNotas {
    public static void main(String[] args) {
        List<Double> notas = new ArrayList<>();
        notas.add(6.0);
        notas.add(7.5);
        notas.add(7.8);
        notas.add(9.9);
        System.out.println(notas);
        double soma = notas.stream().reduce(0.0, Double::sum);
        double media = soma/notas.size();
        System.out.println(soma);
        System.out.printf("a media é: %.2f ", media);
    }
}
