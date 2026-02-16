package ArrayList;

import java.util.ArrayList;

public class Ejemplo2 {
    public class Main {
    public static void main(String[] args) {
        
        ArrayList<Integer> numeros = new ArrayList<>();
        numeros.add(4);
        numeros.add(8);
        numeros.add(12);

        int suma = 0;

        for (Integer num : numeros) {
            suma += num;
        }

        System.out.println("La suma es: " + suma);
    }
}
}
