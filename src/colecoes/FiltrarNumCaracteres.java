package colecoes;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class FiltrarNumCaracteres {
    public static void main(String[] args) {
        List<String> func = new ArrayList<>();
        func.add("beto");
        func.add("belo");
        func.add("bedotre");
        func.add("betrro");
        List<String> filtrados =
                func.stream().filter(f -> f.length() <= 5).collect(Collectors.toList());
        System.out.println(filtrados);
    }
}
