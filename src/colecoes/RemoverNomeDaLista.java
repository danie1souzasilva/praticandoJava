package colecoes;

import java.util.ArrayList;
import java.util.List;

public class RemoverNomeDaLista {
    public static void main(String[] args) {
        List<String> alunos = new ArrayList<>();
        alunos.add("joana");
        alunos.add("lucas");
        alunos.add("pedro");
        alunos.add("antonio");
        System.out.println(alunos);
        alunos.removeIf(a -> a.contains("pedro"));
        System.out.println(alunos);
    }
}
