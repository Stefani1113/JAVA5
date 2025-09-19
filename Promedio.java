import java.util.Scanner;

public class Promedio {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("Ingrese la cantidad de estudiantes: ");
        Integer estudiantes = scan.nextInt();

        System.out.print("Ingrese la primer nota: ");
        double primerNota = scan.nextDouble();

        double suma = primerNota;
        double notaAlta = primerNota;
        double notaBaja = primerNota;

        for (int i = 1; i < estudiantes; i++) {
            System.out.print("Ingrese la nota del estudiante " + i + " : ");
            double nota = scan.nextDouble();
            suma += nota;

            if (nota > notaAlta) {
                notaAlta = nota;
            }else if (nota < notaBaja ){
                notaBaja = nota;
            }
        }

        double promedio = suma / estudiantes;

        System.out.println("El promedio es: " + promedio);
        System.out.println("El nota mas alta es: " + notaAlta);
        System.out.println("El nota mas baja es: " + notaBaja);

        scan.close();
    }
}
