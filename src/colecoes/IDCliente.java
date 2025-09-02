package colecoes;

import java.util.HashMap;
import java.util.Map;

public class IDCliente {
    public static void main(String[] args) {
        Map<Integer, String> cliente = new HashMap<>();
        cliente.put(1, "ana");
        cliente.put(2, "anaa");
        cliente.put(3, "anaaa");
        cliente.put(4, "anaaaa");
        if (cliente.containsKey(3)) {
            System.out.println(cliente.get(3));
        }
    }
}
