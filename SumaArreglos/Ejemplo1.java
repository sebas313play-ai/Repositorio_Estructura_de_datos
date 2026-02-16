package SumaArreglos;

public class Ejemplo1 {
    public class Main {
    public static void main(String[] args) {
        
        int[] numeros = {2, 4, 6, 8, 10};
        int suma = 0;

        for (int i = 0; i < numeros.length; i++) {
            suma += numeros[i];
        }

        System.out.println("La suma total es: " + suma);
    }
}

}
