package praticandoEncapsulamento;

import java.util.ArrayList;
import java.util.List;

public class TesteContato {
    public static void main(String[] args) {
        Contato ana = new Contato("Ana", 991455678);
        Contato bruna = new Contato("bruna ", 991648564);

        List<Contato> contatos = new ArrayList<>();
        contatos.add(ana);
        contatos.add(bruna);

        int indice = 1;
        for (Contato contato : contatos){
            System.out.printf("%d. %s - %s\n", indice++, contato.getNome(), contato.getTelefone());
        }
    }
}
