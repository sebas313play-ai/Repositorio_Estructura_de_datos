package HashMap;

import java.util.HashMap;

public class Ejemplo1 {
    

public class Main {
    public static void main(String[] args) {

        HashMap<String, Integer> personas = new HashMap<>();

        personas.put("Juan", 20);
        personas.put("Ana", 22);
        personas.put("Luis", 18);

        System.out.println("Edad de Ana: " + personas.get("Ana"));
    }
}

}
