import java.util.Scanner;
public class Parcial2Ej8{
	public static void main(String args[]){
	double ahorro=0;
	double depmensual=500;
	double interes=0.09;
	for(int mes=1; mes<=12; mes++){
	ahorro+=depmensual;
	ahorro+=ahorro*interes;
	System.out.println("Mes" + mes + ":$" + ahorro);
	}
	System.out.println("Total ahorrando: $" + ahorro);
	}
}
	