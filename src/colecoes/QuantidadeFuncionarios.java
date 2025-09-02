package colecoes;

import java.util.ArrayList;
import java.util.List;

public class QuantidadeFuncionarios {
    public static void main(String[] args) {
        List<String> funcionarios = new ArrayList<>();
        funcionarios.add("joao");
        funcionarios.add("maria");
        funcionarios.add("ana");
        funcionarios.add("pedro");
        funcionarios.add("antonio");
        //System.out.println(funcionarios.stream().count());
        System.out.println(funcionarios.size());
        System.out.println(funcionarios.get(1));
    }
}
