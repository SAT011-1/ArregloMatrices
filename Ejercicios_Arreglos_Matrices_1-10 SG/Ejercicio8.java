/**
 * @author Santiago González Alberca Mathyel
 */
import java.util.Scanner;

public class Ejercicio8 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int[][] matriz = new int[4][4];
        int sumaDiagonal = 0;

        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                System.out.print("Ingrese el valor de la fila " + i + ", columna " + j + ": ");
                matriz[i][j] = scanner.nextInt();
            }
        }

        System.out.println();
        System.out.println("Diagonal principal:");
        for (int i = 0; i < 4; i++) {
            System.out.println("Posición [" + i + "][" + i + "]: " + matriz[i][i]);
            sumaDiagonal = sumaDiagonal + matriz[i][i];
        }

        System.out.println("Suma de la diagonal principal: " + sumaDiagonal);
    }
}