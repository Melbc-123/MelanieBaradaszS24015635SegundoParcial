import java.util.Scanner;
public class ParcialEj15{
    public static void main(String args[]){
        Scanner s=new Scanner(System.in);
	String paises[]=new String[4], paismayor="";
	double temps[][]=new double[4][3], promedios[]=new double[4], suma, mayorprom=-9999;
	int i, j;
	
	for (i=0; i<4; i++){
	    System.out.println("Ingrese el nombre del país " + (i+1) + ": ");
	    paises[i]=s.nextLine();
	}
	for (i=0; i<4; i++){
	    System.out.println("\nIngrese las 3 temperaturas mensuales de " + paises[i] + ":");
	    for (j=0; j<3; j++){
		System.out.println("Temperatura mes " + (j+1) + ": ");
		temps[i][j]=s.nextDouble();
	    }
	}
	System.out.println("\nTemperaturas Ingresadas");
	for (i=0; i<4; i++){
	    System.out.print(paises[i] + ": ");
	    for (j=0; j<3; j++){
		System.out.println(temps[i][j] + "  ");
	    }
	    System.out.println();
	}
	for (i=0; i<4; i++){
	    suma=0;
	    for (j=0; j<3; j++){
	        suma+=temps[i][j];
	    }
	    promedios[i]=suma/3;
	    if (promedios[i]>mayorprom){
	        mayorprom=promedios[i];
		paismayor=paises[i];
	    }
	}
	System.out.println("\nPromedio Trimestral");
	for (i=0; i<4; i++){
	    System.out.println(paises[i] + ": " + promedios[i]);
	}
	System.out.println("El país con la temperatura media trimestral más alta es: " + paismayor + " con " + mayorprom);
    }
}
	 
