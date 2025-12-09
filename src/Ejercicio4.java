import java.util.Scanner;

public class Ejercicio4 {
    public static int[] vector = new int[20];
    public static int[] vectorMayor = new int[5];
    public static int[] vectorMenor = new int[5];
    public static boolean asc = true;

    public static void cargar() {
        for (int i = 0; i < vector.length; i++) {
            vector[i] = (int) (Math.random() * (800 - 500 + 1) + 500);
        }
    }

    public static void ordenarAscedente() {
        for (int i = 0; i < vector.length; i++) {
            for (int j = 0; j < vector.length - 1; j++) {
                if (vector[j] > vector[j + 1]) {
                    int aux = vector[j];
                    vector[j] = vector[j + 1];
                    vector[j + 1] = aux;
                }
            }
        }
    }

    public static void ordenarDescendente() {
        for (int i = 0; i < vector.length; i++) {
            for (int j = 0; j < vector.length - 1; j++) {
                if (vector[j] < vector[j + 1]) {
                    int aux = vector[j];
                    vector[j] = vector[j + 1];
                    vector[j + 1] = aux;
                }
            }
        }
    }

    public static void vectorMayorMenor() {
        if (asc) {
            for (int i = 0; i < 5; i++) {
                vectorMenor[i] = vector[i];
                vectorMayor[i] = vector[vector.length - 5 + i];
            }
        } else {
            for (int i = 0; i < 5; i++) {
                vectorMayor[i] = vector[i];
                vectorMenor[i] = vector[vector.length - 5 + i];
            }
        }
    }

    public static void menu() {
        Scanner leer = new Scanner(System.in);
        System.out.println("----MENU----");
        System.out.println("1. Ordenar de forma ascendente");
        System.out.println("2. Ordenar de forma descendente");
        System.out.print("Elija una opción: ");
        int opcion = leer.nextInt();

        if (opcion == 1) {
            asc = true;
            ordenarAscedente();
        } else if (opcion == 2) {
            asc = false;
            ordenarDescendente();
        } else {
            System.out.println("Opción incorrecta");
        }
    }

    public static void imprimirVector(int[] v, String mensaje) {
        System.out.println(mensaje);
        for (int j : v) {
            System.out.println(j);
        }
        System.out.println();
    }

    public static void main(String[] args) {
        cargar();
        menu();
        vectorMayorMenor();
        imprimirVector(vector, "Vector ordenado:");
        imprimirVector(vectorMayor, "5 valores mayores:");
        imprimirVector(vectorMenor, "5 valores menores:");
    }
}
