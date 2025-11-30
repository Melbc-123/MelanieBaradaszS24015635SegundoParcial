import java.util.Scanner;
public class Parcial2Ej12{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		double[] ventas = new double[7];
		for (int i = 0; i < 7; i++){
			System.out.print("Venta del día " + (i + 1) + ": ");
			ventas[i] = sc.nextDouble();
		}
		double total = 0;
		for (double v : ventas){
			total += v;
		}
		double mayor = ventas[0];
		int diaMayor = 1;
		for (int i = 1; i < 7; i++){
			if (ventas[i] > mayor){
				mayor = ventas[i];
				diaMayor = i + 1;
			}
		}
		System.out.println("Venta total de la semana: " + total);
		System.out.println("El día con mayor venta es el día " + diaMayor + " con una venta de " + mayor);
	}
}