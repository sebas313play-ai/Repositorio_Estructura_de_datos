package HashTable;

import java.util.Hashtable;

public class Ejemplo3 {
    

public class Main {
    public static void main(String[] args) {

        Hashtable<String, Double> productos = new Hashtable<>();

        productos.put("Laptop", 2500.0);
        productos.put("Mouse", 50.0);
        productos.put("Teclado", 120.0);

        productos.remove("Mouse");

        System.out.println(productos);
    }
}

}
