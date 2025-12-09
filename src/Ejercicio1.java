import java.util.Scanner;

public class Ejercicio1 {
    public  static int[] edad=new int[10];
    public  static String[] nombre=new String[10];
    public static Scanner sc = new Scanner(System.in);
    public static void introducir() {
        for (int i = 0; i < edad.length; i++) {
            System.out.println("Introduce el nombre de la persona " + (i + 1) + ": ");
            nombre[i] = sc.nextLine();
            System.out.println("Introduce la edad de la persona " + (i + 1) + ": ");
            edad[i] = sc.nextInt();
            sc.nextLine();

        }
    }
    public static int menu() {
        System.out.println("Selecciona una opcion:");
        System.out.println("1. Introducir una edad y saldrá un listado con todas las personas de esa edad o una información en caso de que no exista nadie.");
        System.out.println("2. Introducir el nombre y que diga la edad de la persona.");
        return sc.nextInt();
    }
    public static void imprimir() {
        int opcion=menu();
        int cont=0;
        if (opcion==1) {
            System.out.println("Introduce una edad: ");
            int slcEdad =sc.nextInt();

            for (int i=0; i<edad.length; i++) {
                if (edad[i]==slcEdad) {
                    System.out.println(nombre[i]);
                    cont++;
                }
            }
            if (cont==0) {
                System.out.println("No existe nadie con esa edad");
            }

        }else if (opcion==2) {
            sc.nextLine();
            System.out.println("Introduce el nombre para saber su edad: ");
            String slcNombre=sc.nextLine();
            for (int i=0; i<nombre.length; i++) {
                if (nombre[i].equals(slcNombre)) {
                    System.out.println(nombre[i]+" tiene "+edad[i]+" años");
                    cont++;
                }
            }
            if (cont==0) {
                System.out.println("No existe nadie con ese nombre");
            }
        }else{
            System.out.println("Opcion no disponible");
        }

    }
    public static void main(String[] args) {
        introducir();
        imprimir();
    }
}
