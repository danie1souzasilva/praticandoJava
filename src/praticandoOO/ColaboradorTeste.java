package praticandoOO;

public class ColaboradorTeste {
    public static void main(String[] args) {
        Colaborador jao = new Colaborador();
        jao.nome = "jão";
        jao.cargo = "escriturário";
        jao.nivel = 1;

        jao.atualizarDados("acessor 3 treinee", 2);
    }
}
