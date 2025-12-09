import java.util.Scanner;
public class Ejercicio3 {
    public static String[] paises = new String[5];
    public static int[] habitantes = new int[5];
    public static Scanner sc = new Scanner(System.in);

    public static void cargar() {
        for (int i = 0; i < paises.length; i++) {
            System.out.print("Ingrese el nombre del país: ");
            paises[i] = sc.next();

            System.out.print("Ingrese la cantidad de habitantes: ");
            habitantes[i] = sc.nextInt();
        }
    }

    public static void ordenarPorNombre() {
        for (int k = 0; k < paises.length - 1; k++) {
            for (int i = 0; i < paises.length - 1 - k; i++) {
                if (paises[i].compareToIgnoreCase(paises[i + 1]) > 0) {

                    String auxPais = paises[i];
                    paises[i] = paises[i + 1];
                    paises[i + 1] = auxPais;

                    int auxHab = habitantes[i];
                    habitantes[i] = habitantes[i + 1];
                    habitantes[i + 1] = auxHab;
                }
            }
        }
    }

    public static void ordenarPorHabitantes() {
        for (int k = 0; k < habitantes.length - 1; k++) {
            for (int i = 0; i < habitantes.length - 1 - k; i++) {
                if (habitantes[i] < habitantes[i + 1]) {

                    int auxHab = habitantes[i];
                    habitantes[i] = habitantes[i + 1];
                    habitantes[i + 1] = auxHab;

                    String auxPais = paises[i];
                    paises[i] = paises[i + 1];
                    paises[i + 1] = auxPais;
                }
            }
        }
    }

    public static void mostrar() {
        for (int i = 0; i < paises.length; i++) {
            System.out.println(paises[i] + " - " + habitantes[i] + " habitantes");
        }
    }

    public static void main(String[] args) {

        cargar();

        System.out.println("\n--- Ordenados alfabéticamente ---");
        ordenarPorNombre();
        mostrar();

        System.out.println("\n--- Ordenados por habitantes (mayor a menor) ---");
        ordenarPorHabitantes();
        mostrar();
}
}