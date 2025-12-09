import java.util.Scanner;

public class Ejercicio6 {
    public static String[] nombres = new String[10];
    public static int[] edad = new int[10];
    public static Scanner sc = new Scanner(System.in);

    public static void cargar() {
        for (int i = 0; i < nombres.length; i++) {
            System.out.print("Introduce el nombre de la persona numero " + (i + 1) + ": ");
            nombres[i] = sc.nextLine();
            System.out.print("Introduce la edad de la persona numero " + (i + 1) + ": ");
            edad[i] = sc.nextInt();
            sc.nextLine();
        }
    }

    public static void mayormenor(int[] s, String[] d) {
        for (int k = 0; k < s.length - 1; k++) {
            for (int f = 0; f < s.length - 1 - k; f++) {
                if (s[f] < s[f + 1]) {
                    int aux = s[f];
                    s[f] = s[f + 1];
                    s[f + 1] = aux;

                    String auxNom = d[f];
                    d[f] = d[f + 1];
                    d[f + 1] = auxNom;
                }
            }
        }
    }

    public static void imprimirletras() {
        System.out.println("Nombres empiezan por 'a' o 'm' y pertenecen a personas mayores de edad.");
        char letra=' ';
        for (int i = 0; i < nombres.length; i++) {
            letra = nombres[i].toLowerCase().charAt(0);
            if(letra =='a' || letra == 'm' && edad[i]>17){
                System.out.println(nombres[i]+""+edad[i]);
            }
        }
    }

    public static void ordenarMenorMayor(int[] v, String[] z) {
        for (int i = 0; i < v.length - 1; i++) {
            for (int j = 0; j < v.length - 1 - i; j++) {
                if (v[j] > v[j + 1]) {
                    int aux = v[j];
                    String aux1 = z[j];
                    v[j] = v[j + 1];
                    z[j] = z[j + 1];
                    v[j + 1] = aux;
                    z[j + 1] = aux1;
                }
            }
        }
    }

    public static void imrimirmenores() {
        System.out.println(" Menor a mayor teniendo en cuenta solo los menores de edad.");
        for (int i = 0; i < nombres.length; i++) {
            if (edad[i] < 18) {
                System.out.println(nombres[i] + "=" + edad[i]);
            }

        }
    }

    public static void imprimirmayores() {
        System.out.println(" Mayores de edad");
        for (int i = 0; i < nombres.length; i++) {
            if (edad[i] > 17) {
                System.out.println(nombres[i] + "=" + edad[i]);
            }

        }
    }

    public static void main(String[] args) {
        cargar();
        mayormenor(edad, nombres);
        imprimirletras();
        ordenarMenorMayor(edad, nombres);
        imrimirmenores();
        imprimirmayores();
        System.out.println();
    }
}



