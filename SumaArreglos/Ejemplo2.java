package SumaArreglos;

public class Ejemplo2 {
    public class Main {
    public static void main(String[] args) {
        
        int[] numeros = {-3, 5, -2, 8, 4};
        int suma = 0;

        for (int numero : numeros) {
            if (numero > 0) {
                suma += numero;
            }
        }

        System.out.println("La suma de positivos es: " + suma);
    }
}

}
