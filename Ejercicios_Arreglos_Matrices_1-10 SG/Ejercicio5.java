/**
 * @author Santiago González Alberca Mathyel
 */
import java.util.Scanner;

public class Ejercicio5 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int[] numeros = new int[12];
        int ingresado;

        for (int i = 0; i < 12; i++) {
            do {
                System.out.print("Ingrese un número positivo para la posición " + i + ": ");
                ingresado = scanner.nextInt();
                if (ingresado <= 0) {
                    System.out.println("Debe ser un número positivo. Intente de nuevo.");
                }
            } while (ingresado <= 0);

            numeros[i] = ingresado + i;
        }

        System.out.println();
        System.out.println("Arreglo final:");
        for (int i = 0; i < 12; i++) {
            System.out.println("Posición " + i + ": " + numeros[i]);
        }
    }
}