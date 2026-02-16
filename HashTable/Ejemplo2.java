package HashTable;

import java.util.Hashtable;

public class Ejemplo2 {
    

public class Main {
    public static void main(String[] args) {

        Hashtable<String, Integer> notas = new Hashtable<>();

        notas.put("Luis", 85);
        notas.put("María", 90);
        notas.put("Pedro", 78);

        if (notas.containsKey("María")) {
            System.out.println("María está registrada con nota: " + notas.get("María"));
        }

        System.out.println("Total de estudiantes: " + notas.size());
    }
}

}
