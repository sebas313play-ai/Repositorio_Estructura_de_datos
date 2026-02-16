package ArrayList;

import java.util.ArrayList;

public class Ejemplo3 {
    public class Main {
    public static void main(String[] args) {
        
        ArrayList<Integer> numeros = new ArrayList<>();
        numeros.add(3);
        numeros.add(6);
        numeros.add(9);
        numeros.add(12);

        numeros.removeIf(num -> num % 2 == 0);

        System.out.println(numeros);
    }
}

}
