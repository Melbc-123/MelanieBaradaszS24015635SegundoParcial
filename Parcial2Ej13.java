import java.util.Scanner;
public class Parcial2Ej13{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		int[][] matriz = new int[3][4];
		for (int i = 1; i <= 12; i++){
			System.out.println("Estudiante " + i);
			System.out.print("Nivel (0=Básico, 1=Medio, 2=Perfeccionamiento): ");
			int nivel = sc.nextInt();
			System.out.print("Idioma (0=Inglés, 1=Francés, 2=Alemán, 3=Ruso): ");
			int idioma = sc.nextInt();
			matriz[nivel][idioma]++;
		}
		System.out.println("\nMatriz de alumnos (niveles × idiomas):");
		for (int i = 0; i < 3; i++) {
			for (int j = 0; j < 4; j++) {
				System.out.print(matriz[i][j] + "\t");
			}
			System.out.println();
		}
	}
}