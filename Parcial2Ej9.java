import java.util.Scanner;
public class Parcial2Ej9{
	public static void main(String args[]){
	Scanner sc=new Scanner(System.in);
	double[] cali=new double[6];
	double sum=0;
		for(int i=0;i<cali.length;i++){
		System.out.print("Ingresa la calificacion del estudiantes " + (i+1) + ": ");
		cali[i]=sc.nextDouble();
		sum+=cali[i];
		}
	double prom=sum/cali.length;
	System.out.println("Calificaciones ingresadas: ");
	for(int i=0;i<cali.length;i++){
	System.out.println("Estudiante "+ (i+1) + ": " +cali[i]);
	}
	System.out.println("Promedio general del grupo: " + prom);
	}
}