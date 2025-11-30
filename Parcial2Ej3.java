import java.util.Scanner;
public class Parcial2Ej3{
	public static void main(String args[]){
	Scanner sc=new Scanner(System.in);
	int opc;
	boolean seguir=true;
	while(seguir){
	System.out.println("CAJERO AUTOMATICO");
	System.out.println("Que opcion desea realizar: 1.-Consulta, 2.-Pago del mes, 3.-Pago de adeudo, 4.-Salir");
	opc=sc.nextInt();
	switch(opc){
		case 1:
		System.out.println("Su adeudo es de $1,000.00");
		break;
		case 2:
		System.out.println("Pago del mes realizado");
		System.out.println("Su adeudo es de $1,000.00");
		break;
		case 3:
		System.out.println("Pago de adeudo realizado");
		System.out.println("Su adeudo total es de $1,000.00");
		break;
		case 4:
		System.out.println("Gracias, Hasta luego");
		return;
		default:
		System.out.println("Opcion no valida, intente con: 1,2,3 o 4");
	}
	System.out.println("Deseas realizar otro servicio (si/no): ");
	seguir=sc.next().equalsIgnoreCase("si");
	}
	System.out.println("Gracias, Hasta luego!");
	}
}

