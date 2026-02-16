package ArrayList;

import java.util.ArrayList;

public class Ejemplo1 {
    public class Main {
    public static void main(String[] args) {
        
        ArrayList<Integer> numeros = new ArrayList<>();

        numeros.add(5);
        numeros.add(10);
        numeros.add(15);

        for (Integer num : numeros) {
            System.out.println(num);
        }
    }
}
}
