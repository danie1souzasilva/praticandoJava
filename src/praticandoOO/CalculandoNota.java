package praticandoOO;

public class CalculandoNota {
    String nome;
    Double matematica;
    Double portugues;

    public void medias(){
        Double media = (portugues + matematica)/2;
        System.out
                .printf("nome: %s\nnota portugues: %.1f\nnota matematica: %.1f\nE a média é: %.1f", nome, portugues, matematica, media);
    }
}
