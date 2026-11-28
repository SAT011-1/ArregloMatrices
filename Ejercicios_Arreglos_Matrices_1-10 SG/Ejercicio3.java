/**
 * @author Santiago González Alberca Mathyel
 */
import java.util.Scanner;

public class Ejercicio3 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int[] numeros = new int[15];
        int mayor;
        int menor;
        int posMayor = 0;
        int posMenor = 0;

        for (int i = 0; i < 15; i++) {
            System.out.print("Ingrese el número entero " + (i + 1) + " de 15: ");
            numeros[i] = scanner.nextInt();
        }

        mayor = numeros[0];
        menor = numeros[0];

        for (int i = 1; i < 15; i++) {
            if (numeros[i] > mayor) {
                mayor = numeros[i];
                posMayor = i;
            }
            if (numeros[i] < menor) {
                menor = numeros[i];
                posMenor = i;
            }
        }

        System.out.println("Número mayor: " + mayor);
        System.out.println("Número menor: " + menor);
        System.out.println("Posición del mayor: " + posMayor);
        System.out.println("Posición del menor: " + posMenor);
    }
}