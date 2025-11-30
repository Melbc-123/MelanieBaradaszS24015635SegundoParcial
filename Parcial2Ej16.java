import java.util.Scanner;
public class Parcial2Ej16{
    public static void main(String args[]){
	Scanner s=new Scanner(System.in);
	String articulos[][]=new String[3][3], nombres[]={"Camisa", "Zapato", "Pantalón"};
	int i;
	System.out.println("Registro de Artículos de la Tienda");

	for (i=0; i<3; i++){
	    articulos[i][0]=nombres[i];
	    System.out.println("Artículo: " + nombres[i]);
	    
	    System.out.println("Ingresa la talla:");
	    articulos[i][1]=s.next();
	    
	    System.out.println("Ingresa el color:");
	    articulos[i][2]=s.next();

	    System.out.println();	    
	}
	System.out.println("================================");
	System.out.println("Artículo        Talla        Color");
	System.out.println("================================");
	
	for (i=0; i<3; i++){
	    System.out.println(articulos[i][0] + "        " + articulos[i][1] + "      " + articulos[i][2]);
	}
	System.out.println("================================");
    }
}
	
	