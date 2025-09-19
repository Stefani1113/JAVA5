import java.util.Scanner;

public class Conversor {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("Ingrese los segundos: ");
        int segundos = scan.nextInt();

        int horas = segundos / 3600;
        int minutos = (segundos % 3600) / 60;
        int segundos1 = segundos % 60;

        System.out.printf("%02d:%02d:%02d%n", horas, minutos, segundos1);

        scan.close();
    }
}
