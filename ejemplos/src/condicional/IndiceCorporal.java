/*
 * Objetivo: calcular el indice de masa coroporal de una persona 
 * e indicar el estado en el que se encuentra esa persona.
 */

package condicional;

import java.util.Scanner;

public class IndiceCorporal {

	public static void main(String[] args) {
		
		float peso;
		float altura;
		String diagnostico = null;
		
		float imc;
		
		Scanner teclado = new Scanner(System.in);
		System.out.println("Introduce tu peso: ");
		peso = teclado.nextFloat();
		
		System.out.println("Introduce tu altura en metros: ");
		altura = teclado.nextFloat();
		
		imc = peso/(altura*altura);
		
		if ((imc >=16 )&&(imc < 17)) {
			
			diagnostico = "infrapeso";			
		}else if (imc< 18) {
			diagnostico = "Bajo peso";
		}else if (imc<25) {
			diagnostico = "Peso normal (saludable)";
		}else if (imc <30) {
			diagnostico = "Obesidad de grado I";
		}else if (imc<35) {
			diagnostico = "Obesidad de grado II ";
		}else if (imc <40) {
			diagnostico = "Obesidad de grado III ";
		}else if (imc > 40) {
			diagnostico = "Obesidad de grado IV";
		}
		
		System.out.println("Para un peso de " + peso + "kg y una altura de " +
				altura + "m: \nEl indice de masa corporal es de: " + imc + 
				"\nTiene " + diagnostico);
		
	}

}
