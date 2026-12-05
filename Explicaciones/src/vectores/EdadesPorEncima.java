/*
 * Objetivo: Calcular la media de todas las edades y mostrar las edades que estan por encima de la media y las posiciones que ocupa.
 * 
 */

package vectores;

public class EdadesPorEncima {
public static void main(String[] args) {
		
		
		int edad[]; //Esta es la declaración
		edad = new int[30]; //Instanciación 
		
		int suma = 0;
		double media;
		int contadorMedia =0;
		
		for (int i =0; i<edad.length; i++) { //Añadir los valores al vector    //edad.length -> da el tamaño del vector
			edad[i] = (int) (Math.random()*50);
		}
		
		for (int i=0; i<edad.length; i++) {//Recorre el vector
			System.out.println("En la posición " + i + " la edad es " + edad[i]); 
			suma = suma + edad[i];
				
		}
		
		media = (double)suma / edad.length;
		
		System.out.println("La media de edad es: " + media);
		
		for (int i = 0;  i<edad.length; i++) { //Recorre el vector y compara si una nota es mayor que la media
			if (edad[i] > media) {
				System.out.println("El numero " + edad[i] + " es mayor que la media, y esta en la posición: " + i);
				contadorMedia = contadorMedia + 1;
			}
			
		}
		System.err.println("Hay " + contadorMedia + " edades superiores a la media");
		
	}

}
