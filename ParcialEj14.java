import java.util.Scanner;
public class ParcialEj14{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		String[] nombres = new String[4];
		int[][] sueldos = new int[4][3];
		int[] acumulados = new int[4];
		for (int i = 0; i < 4; i++){
			System.out.print("Nombre del empleado " + (i + 1) + ": ");
			nombres[i] = sc.nextLine();

			System.out.println("Ingresa los sueldos de los últimos 3 meses:");
			for (int j = 0; j < 3; j++) {
				System.out.print("Mes " + (j + 1) + ": ");
				sueldos[i][j] = sc.nextInt();
			}
			sc.nextLine();
		}
		for (int i = 0; i < 4; i++){
			int suma = 0;
			for (int j = 0; j < 3; j++){
				suma += sueldos[i][j];
			}
			acumulados[i] = suma;
		}
		int totalGeneral = 0;
		for (int total : acumulados){
			totalGeneral += total;
		}
		int mayor = acumulados[0];
		String empMayor = nombres[0];

		for (int i = 1; i < 4; i++){
			if (acumulados[i] > mayor){
				mayor = acumulados[i];
				empMayor = nombres[i];
			}
		}
		System.out.println("\n----------------------------------------------");
		System.out.println("Empleado\tMes1\tMes2\tMes3\tTotal");
		System.out.println("----------------------------------------------");
		for (int i = 0; i < 4; i++) {
			System.out.println(nombres[i] + "\t\t" +
				sueldos[i][0] + "\t" +
				sueldos[i][1] + "\t" +
				sueldos[i][2] + "\t" +
				acumulados[i]);
		}
		System.out.println("----------------------------------------------");
		System.out.println("Total general pagado: " + totalGeneral);
		System.out.println("Empleado con mayor ingreso: " + empMayor + " (" + mayor + ")");
	}
}