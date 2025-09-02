package praticandoEncapsulamento;

public class TesteBateria {
    public static void main(String[] args) {
        Bateria bateria = new Bateria(100);
        System.out.println(bateria.getNivel());
        bateria.setNivel(1011);
        System.out.println(bateria.getNivel());
        bateria.setNivel(20);
        System.out.println(bateria.getNivel());


    }
}
