package praticandoEncapsulamento;

public class CadastrandoVeiculos {
    private String modelo;
    private String placa;
    private Integer ano;

    public CadastrandoVeiculos(String modelo, String placa, Integer ano) {
        this.modelo = modelo;
        this.placa = placa;
        this.ano = ano;
    }

    public String getModelo() {
        return modelo;
    }

    public String getPlaca() {
        return placa;
    }

    public Integer getAno() {
        return ano;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }
}
