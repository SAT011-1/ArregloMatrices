/**
 * @author Santiago González Alberca Mathyel
 */
import java.util.Scanner;

public class Ejercicio10 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int[][] matriz = new int[3][5];
        int ingresado;

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 5; j++) {
                System.out.print("Ingrese el valor de la fila " + i + ", columna " + j + ": ");
                ingresado = scanner.nextInt();
                matriz[i][j] = ingresado + (i * j);
            }
        }

        System.out.println();
        System.out.println("Matriz resultante:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 5; j++) {
                System.out.print(matriz[i][j] + "\t");
            }
            System.out.println();
        }
    }
}