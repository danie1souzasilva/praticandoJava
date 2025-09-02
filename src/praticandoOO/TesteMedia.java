package praticandoOO;

public class TesteMedia {
    public static void main(String[] args) {
        CalculandoNota notas = new CalculandoNota();
        notas.nome = "jão";
        notas.matematica = 10.00;
        notas.portugues = 8.50;

        notas.medias();
    }
}
