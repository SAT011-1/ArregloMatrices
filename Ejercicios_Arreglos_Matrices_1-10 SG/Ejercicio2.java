/**
 * @author Santiago González Alberca Mathyel
 */
import java.util.Scanner;

public class Ejercicio2 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double[] numeros = new double[10];
        double suma = 0;
        double promedio;

        for (int i = 0; i < 10; i++) {
            System.out.print("Ingrese el número real " + (i + 1) + " de 10 (decimales con coma o punto): ");
            numeros[i] = Double.parseDouble(scanner.next().replace(',', '.'));
            suma = suma + numeros[i];
        }

        promedio = suma / 10;

        System.out.println("Suma total: " + suma);
        System.out.println("Promedio: " + promedio);
    }
}