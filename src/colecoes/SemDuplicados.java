package colecoes;

import java.util.HashSet;
import java.util.Set;

public class SemDuplicados {
    public static void main(String[] args) {
        Set<String> eventos = new HashSet<>();
        eventos.add("AI conference");
        eventos.add("AI summit");
        eventos.add("cloud expo");
        eventos.add("AI conference Brasil");
        eventos.add("AI conference");
        System.out.println(eventos);
    }
}
