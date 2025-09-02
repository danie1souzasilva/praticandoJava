package praticandoOO;

public class TabelaProduto {
    String nome;
    Double preco;
    Integer quantidade;
    public void imprimeDados(){
        System.out.printf("nome: %s, preço: %.2f, quantidade: %d", nome, preco, quantidade);
    }
}
