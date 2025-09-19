import java.util.Scanner;

public class NumeroMagico{
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("Ingrese un número de mas de un dígito: ");
        int numero = scan.nextInt();
        
        while (numero >= 10) {
            int suma = 0;
            while (numero > 0) {
                int dígito = numero % 10;
                suma += dígito;
                numero = numero / 10;
            }
            numero = suma;
        }
        if (numero == 1) {
                System.out.print("Es un número mágico");
        }else{
            System.out.print("No es un número mágico");
        }

            scan.close();
    }
}