import java.util.Scanner;

public class Examen {
    public static void main(String[] args) {
Scanner scanner = new Scanner(System.in);

String[] mosaicos = { " . ", "[#]", "~~~", "^Y^" };
        String[] materiales = { "suelo", "pared", "agua", "árbol" };

        int filas = 15;
        int columnas = 30;

        int filaCursor = 7;
        int columnaCursor = 15;

        
        int[][] mapa = new int[filas][columnas];

        boolean jugando = true;

    
        
            
        }

        scanner.close();
        System.out.println("Programa finalizado.");
    }

    static void limpiarPantalla() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
}