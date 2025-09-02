package praticandoOO;

public class Livro {

    String titulo;
    String autor;
    Integer paginas;

    public void pegarDados(){
        System.out.printf(" \"%S\"  de %s com %d paginas ", titulo, autor, paginas);
    }
}
