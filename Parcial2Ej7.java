import java.util.Scanner;
public class Parcial2Ej7{
public static void main(String args[]){
	Scanner sc=new Scanner(System.in);
	System.out.println("Ingresa un numero entero: ");
	int numero=sc.nextInt();
	System.out.println("Tabla de multiplicar del" + numero);
	for(int i=1; i<=10; i++){
	System.out.println(numero + "x" + i + "=" + (numero*i));
	}
	}
}
