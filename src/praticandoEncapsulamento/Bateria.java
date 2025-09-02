package praticandoEncapsulamento;

public class Bateria {
    private Integer nivel;

    public Bateria(Integer nivel) {
            this.nivel = nivel;
    }

    public void setNivel(Integer nivel) {
        try {
            if (nivel > 0 && nivel <= 100) {
                this.nivel = nivel;
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public String getNivel() {
        if (nivel > 80 && nivel <= 100){
            return "bateria cheia -> " + nivel;
        }else if (nivel <= 79 && nivel >= 21){
            return "bateria OK -> " + nivel;
        }else {
            return "bateria fraca -> " + nivel;
        }

    }

}
