import java.util.Scanner;
public class Parcial2Ej11{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		int[] numeros = new int[8];
		for (int i = 0; i < 8; i++){
			System.out.print("Ingresa el número " + (i + 1) + ": ");
			numeros[i] = sc.nextInt();
		}
			System.out.print("Ingresa un número a buscar: ");
			int buscar = sc.nextInt();

			boolean existe = false;
			for (int n : numeros){
			if (n == buscar){
			existe = true;
			break;
			}
		}
		if (existe)
			System.out.println("El número Si se encuentra en el arreglo.");
		else
			System.out.println("El número NO se encuentra en el arreglo.");
	}
}