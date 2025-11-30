import java.util.Scanner;
public class Parcial2Ej4{
	public static void main(String args[]){
	Scanner sc=new Scanner(System.in);
	double monto;
	boolean opcion=true;
	while(opcion){
	System.out.println("Cajero automatico");
	System.out.println("Su saldo disponible es de $5,000.00");
	System.out.println("Cual es el monto que desea retirar");
	monto=sc.nextDouble();
		if(monto<=5000){
		System.out.println("Su monto de " + monto + "  sera realizado en un momento");
		}else
		System.out.println("Saldo insuficiente");
	System.out.println("Desea realizar otra opcion (si/no)");
	opcion=sc.next().equalsIgnoreCase("si");
	System.out.println("Gracias, lindo dia");
	}
	}
}
