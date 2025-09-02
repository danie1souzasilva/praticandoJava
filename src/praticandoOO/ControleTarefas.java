package praticandoOO;

public class ControleTarefas {
    String descricao;
    String status;

    public ControleTarefas(String descricao, String status) {
        this.descricao = descricao;
        this.status = status;
    }

    public void descricaoStatus(){
        System.out.printf("tarefa: %s - status: %s\n", descricao, status);


    }

    @Override
    public String toString() {
        return "(descrição: " + descricao + "status: " + status + ")\n" ;
    }
}
