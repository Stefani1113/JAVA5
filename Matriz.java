import java.util.Scanner;

public class Matriz {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("Ingrese el numero de filas: ");
        int filas = scan.nextInt();

        System.out.print("Ingrese el numero de columnas: ");
        int columnas = scan.nextInt();

        int[][] original = new int[filas][columnas];
        System.out.println("Ingrese los elementos de la matriz: ");
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                original[i][j] = scan.nextInt();
            }
        }

        int[][] traspuesta = new int[columnas][filas];
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                traspuesta[j][i] = original[i][j];
            }
        }

        System.out.println("Matriz transpuesta: ");
        for (int i = 0; i < columnas; i++) {
            for (int j = 0; j < filas; j++) {
                System.out.print(traspuesta[i][j] + " ");
            }

            System.out.println();
        }

        scan.close();
    }
}
