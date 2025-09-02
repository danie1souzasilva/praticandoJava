package IF;

import java.time.DayOfWeek;
import java.time.LocalDate;

public class DiaUtil {
    public static String getDiaUtil(){
        DayOfWeek dia = LocalDate.now().getDayOfWeek();
        switch (dia){
            case MONDAY:return "segunda";

            case TUESDAY:return "terça";

            case WEDNESDAY:return "quarta";

            case THURSDAY: return "quinta";

            case FRIDAY:return "sexta";

            default:return "dia inválido";
        }

    }
    public static void main(String[] args) {
        System.out.println("Hoje é: " + getDiaUtil());

    }
}
