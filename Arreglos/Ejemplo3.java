package Arreglos;

public class Ejemplo3 {
    public class Main {
    public static void main(String[] args) {
        
        int[] numeros = {3, 8, 15, 20, 7, 10};
        int contador = 0;

        for (int numero : numeros) {
            if (numero % 2 == 0) {
                contador++;
            }
        }

        System.out.println("Cantidad de números pares: " + contador);
    }
}

}
