import java.util.Scanner;

public class Parcial2Ej6{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);

        int cuentaAprobados = 0;
        int cuentaReprobados = 0;
        double acumuladoNotas = 0;

        for(int indice = 1; indice <= 5; indice++){
            System.out.println("Ingresa la nota del estudiante " + indice + " (1 a 10):");
            double notaIngresada = sc.nextDouble();

            acumuladoNotas += notaIngresada;

            if(notaIngresada >= 6){
                cuentaAprobados++;
            } else {
                cuentaReprobados++;
            }
        }

        double promedioGrupo = acumuladoNotas / 5;

        System.out.println("\n--- Resultados finales ---");
        System.out.println("Aprobados: " + cuentaAprobados);
        System.out.println("Reprobados: " + cuentaReprobados);
        System.out.println("Promedio general del grupo: " + promedioGrupo);
    }
}
