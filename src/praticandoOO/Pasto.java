package praticandoOO;

public class Pasto {
    String local;
    Double temperatura;

    public void mostrarDados(){

        if (temperatura >= 35.0) {
            System.out
                    .printf
                            ("sensor no local: %s\ntemperatura: %.1f°C\nAlerta temperatura acima do limite" , local, temperatura);
        }else {
            System.out
                    .printf
                            ("sensor no local: %s\n temperatura: %.1f°C\n temperatura dentro do esperado \n", local, temperatura);
        }
    }
}
