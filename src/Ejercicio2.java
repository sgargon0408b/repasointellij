import java.util.Scanner;

public class Ejercicio2 {
    public  static double[] CursoA=new double[5];
    public  static double[] CursoB=new double[5];
    public static void cargar(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Notas del Curso A");
        for(int i=0;i<CursoA.length;i++){
            System.out.println("Alumno "+(i+1)+" : ");
            CursoA[i]=sc.nextDouble();
        }
        System.out.println("Notas del Curso B");
        for(int i=0;i<CursoB.length;i++){
            System.out.println("Alumno "+(i+1)+" : ");
            CursoB[i]=sc.nextDouble();
        }
    }
    public static void imprimir(){
        double mediaA=0;
        double mediaB=0;
        for(int i=0;i<CursoA.length;i++){
            mediaA+=CursoA[i];
            mediaB+=CursoB[i];
        }
        mediaA=mediaA/CursoA.length;
        mediaB=mediaB/CursoB.length;
        if(mediaA>mediaB){
            System.out.println("El Curso A ha sacado mejor media");
        }else if(mediaA<mediaB){
            System.out.println("El Curso B ha sacado mejor media");
        }else{
            System.out.println("Han sacado la misma media");
        }
    }
    public static void main(String[] args) {cargar();
        imprimir();
    }
}
