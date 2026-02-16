package Arreglos;

public class Ejemplo2 {
    public class Main {
    public static void main(String[] args) {
        
        int[] numeros = {12, 45, 7, 89, 23};
        int mayor = numeros[0];

        for (int i = 1; i < numeros.length; i++) {
            if (numeros[i] > mayor) {
                mayor = numeros[i];
            }
        }

        System.out.println("El número mayor es: " + mayor);
    }
}

}
