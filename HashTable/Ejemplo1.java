package HashTable;

import java.util.Hashtable;

public class Ejemplo1 {
    

public class Main {
    public static void main(String[] args) {

        Hashtable<String, String> agenda = new Hashtable<>();

        agenda.put("Juan", "3001234567");
        agenda.put("Ana", "3109876543");
        agenda.put("Carlos", "3204567890");

        System.out.println("Teléfono de Ana: " + agenda.get("Ana"));
    }
}

}
