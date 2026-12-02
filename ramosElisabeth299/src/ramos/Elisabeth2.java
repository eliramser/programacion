/*
 * Objetivo: Calculo con temperaturas maximas
 * Nombre: Elisabeth Ramos Seron 
 * Fecha: 26/11/2026
 */

package ramos;

public class Elisabeth2 {

	public static void main(String[] args) {
		

		double[] temperaturasAltas = {25.55, 0.68, 25.47, 14.35, 8.15, 8.74, 4.58, 16.12, 30.98, 16.13, 23.28, 16.99, 7.84, 27.53, -3.64, 29.53, 6.04, 11.08, 12.27};
		System.out.println("La temperatura mas alta es: " + temperaturaMayor(temperaturasAltas));
		
		System.out.println("\nLa media de los dias impares es: " + temperaturaMediaDiasImpares(temperaturasAltas));
	}
	
	//Calculo de la temperatura mas alta
	public static double temperaturaMayor(double[] temperaturas) {
		
		double temperaturaAlta = 0;
	
		
		for (int i = 0; i< temperaturas.length; i++) {
			
			if(temperaturas[i] > temperaturaAlta) {
				temperaturaAlta = i;
			}
		}
		
		return temperaturaAlta;
	}
	
	//Calculo de la media registrada en impares
	public static double temperaturaMediaDiasImpares(double[] temperaturas) {
		
		double resultado, sumaMedia =0;
		int contadorImpares = 0;
		
		for(int i = 0; i<temperaturas.length; i++) {
			
			if ((i%2) != 0) {
				sumaMedia = sumaMedia + temperaturas[i];
				contadorImpares++;
			}
		}
		
		resultado = sumaMedia / contadorImpares;
		return resultado;	
	}
	


}
