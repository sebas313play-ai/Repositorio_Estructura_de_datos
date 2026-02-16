package SumaArreglos;

public class Ejemplo3 {
    public class Main {
    public static void main(String[] args) {
        
        int[] a = {1, 2, 3};
        int[] b = {4, 5, 6};
        int[] resultado = new int[a.length];

        for (int i = 0; i < a.length; i++) {
            resultado[i] = a[i] + b[i];
        }

        for (int i = 0; i < resultado.length; i++) {
            System.out.println(resultado[i]);
        }
    }
}

}
