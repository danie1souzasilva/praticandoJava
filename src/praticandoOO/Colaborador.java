package praticandoOO;

public class Colaborador {
    String nome;
    String cargo;
    int nivel;

    void atualizarDados(String novoCargo, int novoNivel){
        cargo = novoCargo;
        nivel = novoNivel;
        System.out.println("novo cargo: " + novoCargo +"\nnovo nivel:" + novoNivel);
    }
}
