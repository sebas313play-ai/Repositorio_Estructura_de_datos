package HashMap;

import java.util.HashMap;

public class Ejemplo2 {
    

public class Main {
    public static void main(String[] args) {

        HashMap<String, Double> productos = new HashMap<>();

        productos.put("Laptop", 2500.0);
        productos.put("Mouse", 50.0);

        if (productos.containsKey("Mouse")) {
            System.out.println("El producto existe y cuesta: " + productos.get("Mouse"));
        }
    }
}

}
