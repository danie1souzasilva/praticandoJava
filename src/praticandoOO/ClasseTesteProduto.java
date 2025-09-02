package praticandoOO;

public class ClasseTesteProduto {
    public static void main(String[] args) {
        TabelaProduto mouse = new TabelaProduto();
        mouse.nome = "mouse";
        mouse.preco = 159.90;
        mouse.quantidade = 50;

        mouse.imprimeDados();
    }
}
