/*
 * Objetivo: guardar edades en un vector y calcular la media.
 * Nombre: Elisabeth Ramos Serón 
 * Fecha: 15/10/2026
 */


package vectores;

import java.util.Scanner;

public class Edades {

	public static void main(String[] args) {
		
		Scanner teclado = new Scanner(System.in);
		
		//int[] edad, hijos -> Al ponerle los corchetes al tipo, todo lo que vaya a continuación son vectores
		
		final int TAMANYO = 30; //Crear una constante para si hay algun cambio sea mas rapido
		
		int edad[]; //Esta es la declaración
		edad = new int[30]; //Instanciación 
		
		int suma = 0;
		double media;
		
		for (int i =0; i<edad.length; i++) { //Añadir los valores al vector    //edad.length -> da el tamaño del vector
			edad[i] = (int) (Math.random()*50);
		}
		
		for (int i=0; i<edad.length; i++) {
			System.out.println("En la posición " + i + " la edad es " + edad[i]); //Recorre el vector
			suma = suma + edad[i];
				
		}
		
		media = (double)suma / edad.length;
		System.out.println("La media de edad es: " + media);
		
		//La posicion que ocupa la primera aparición de una edad pedida al usuario.
		
		int edadPedida;
		
		System.out.println("Dime una edad: ");
		edadPedida = teclado.nextInt();
		boolean edadEncontrada = false;
		int i = 0;
		int contadorEdad =0;
	
		//do {
			
			//if (edad[i] == edadPedida) {
			//	edadEncontrada = true;
				//contadorEdad = contadorEdad + 1;
			//}
		//	i++;
			
		//} while ( i < edad.length && edadEncontrada == false) ; //edadEncontrada == false
		
		do {
			
			if (edad[i] == edadPedida) {
				contadorEdad = contadorEdad + 1;
			}
		} while (i < edad.length);
		
		if (edadEncontrada == true) {
			System.out.println("En la posicion " + (i-1) + " la edad " + edad[i] + " coincide con la pedida.");
		} else {
			System.out.println("No existe");
		}
		//if (contadorEdad > 1) {
			System.out.println(contadorEdad);
		//}
		
	}
		


}


