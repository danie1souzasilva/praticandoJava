package praticandoEncapsulamento;

public class TesteCadastrandoVeiculo {
    public static void main(String[] args) {
        CadastrandoVeiculos golf = new CadastrandoVeiculos("golf", "ACB2D34", 2026);
        System.out.println(golf.getAno());
        System.out.println(golf.getModelo());
        System.out.println(golf.getPlaca());
    }
}
