package praticandoOO;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ControleTarefaTeste {
    public static void main(String[] args) {
        ControleTarefas controleTarefas1 =
                new ControleTarefas("estudar java","concluido");
        ControleTarefas controleTarefas2 =
                new ControleTarefas("estudar banco de dados", "não iniciado" );
        ControleTarefas controleTarefas3 =
                new ControleTarefas("estudar pithon", "estudar pithon");

        controleTarefas1.descricaoStatus();
        controleTarefas2.descricaoStatus();
        controleTarefas3.descricaoStatus();

        List<ControleTarefas> listaTarefas = new ArrayList<>();
        listaTarefas.add(controleTarefas1);
        listaTarefas.add(controleTarefas2);
        listaTarefas.add(controleTarefas3);

        System.out.println(listaTarefas);
    }
}
