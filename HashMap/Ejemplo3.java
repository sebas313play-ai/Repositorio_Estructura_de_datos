package HashMap;

import java.util.HashMap;

public class Ejemplo3 {
    

public class Main {
    public static void main(String[] args) {

        HashMap<String, Integer> notas = new HashMap<>();

        notas.put("Carlos", 85);
        notas.put("María", 90);
        notas.put("Pedro", 78);

        for (String nombre : notas.keySet()) {
            System.out.println(nombre + " tiene nota: " + notas.get(nombre));
        }
    }
}

}
