import java.util.Scanner;
public class Parcial2Ej17{
    public static void main(String args[]){
        Scanner s=new Scanner(System.in);
	int n;

	System.out.println("¿Cuantos atletas deseas registrar?");
	n=s.nextInt();
	
	String atletas[][]=new String[n][4], linea;
	double mejortiempo=999999;
	int i, indicemejor=0;
	
	System.out.println("---Registro de Atletas---");
	
	for (i=0; i<n; i++){
	    System.out.println("Atleta " + (i+1));
	    
	    System.out.println("Nombre:");
	    atletas[i][0]=s.next();
	
	    System.out.println("Apellido:");
	    atletas[i][1]=s.next();

	    System.out.println("Especialidad (100m, 200m, 400m, etc.):");
	    atletas[i][2]=s.next();

	    System.out.println("Tiempo registrado (segundos):");
  	    atletas[i][3]=s.next();
	
	    double tiempo=Double.parseDouble(atletas[i][3]);
	
	    if (tiempo<mejortiempo){
	        mejortiempo=tiempo;
		indicemejor=i;
	    }
	    System.out.println();
	}
	System.out.println("====================================================");
	System.out.printf("%-12s %-12s %-15s %-10s\n", "Nombre", "Apellido", "Especialidad", "Tiempo");
	System.out.println("====================================================");
	for (i=0; i<n; i++){
	    boolean esmejor=(i==indicemejor);
	        
	    System.out.printf("%-12s %-12s %-15s %-10s\n", atletas[i][0], atletas[i][1], atletas[i][2], atletas[i][3]);
	    if (esmejor){
	        System.out.println("Mejor tiempo");
	    }
	    System.out.println();
	}
	System.out.println("==================================================");
    }
}






	