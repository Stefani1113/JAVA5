import java.util.Scanner;
import java.util.ArrayList;

public class EliminarDuplicados {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese los números separados por espacio: ");
        String linea = sc.nextLine(); 
        
        String[] partes = linea.split(" ");

        ArrayList<Integer> sinDuplicados = new ArrayList<>();

        for (String p : partes) {
            int num = Integer.parseInt(p); 
            if (!sinDuplicados.contains(num)) { 
                sinDuplicados.add(num);
            }
        }
        
        System.out.println("Arreglo sin duplicados: " + sinDuplicados);

        sc.close();
    }
}

