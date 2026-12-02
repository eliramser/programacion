/*
 * Objetivo: Calcular el salario neto de un empleado
 * Nombre: Elisabeth Ramos Serón 
 * Fecha: 29/10/2026
 */

package ramos;

import java.util.Scanner;

public class Elisabeth1 {

	public static void main(String[] args) {
		
		Scanner teclado = new Scanner(System.in);
		
		String nombre;
		double sueldoBase;
		String transporte;
		int anyooAntiguedad;
		
		System.out.print("Introduce tu nombre: ");
		nombre = teclado.nextLine();
		
		System.out.print("Introduce tu sueldo base: ");
		sueldoBase = teclado.nextDouble();
		teclado.nextLine();
		
		if (sueldoBase <= 0) {
			System.out.println("Error! El sueldo base debe ser mayor que 0. Vuelve a intentarlo: ");
			System.out.print("Introduce tu sueldo base: ");
			sueldoBase = teclado.nextDouble();
		}
		
		System.out.print("¿Tienes concedido el completo salarial de transporte?: ");
		transporte = teclado.nextLine();
		
		
		System.out.println("Introduce los años de antiguedad en la empresa: ");
		anyooAntiguedad = teclado.nextInt();
		
		//Calculo sueldo bruto transporte
		
		double sueldoBruto = sueldoBase; //En caso de no tener completos
		
		if (transporte.equalsIgnoreCase("si")) {
			sueldoBruto = sueldoBase + 100;
		}
		
		//Calculo sueldo bruto antiguedad
		
		//if (anyooAntiguedad > 3) {
			
			
		
		//Total impuesto (Retencion)
		
		double totalImpuesto =sueldoBruto;
		int irpf = 0;
		if (sueldoBruto < 1000 ) {
			irpf = 10;
			totalImpuesto = (sueldoBruto * (irpf/100.0));
		} else if((sueldoBruto >1000) || (sueldoBruto<2000 )) {
			totalImpuesto = (sueldoBruto * (15/100));
		} else if (sueldoBruto > 2000) {
			totalImpuesto = (sueldoBruto * (20/100));
		}
		
		//Sueldo Neto
		double sueldoNeto;
		sueldoNeto = sueldoBruto - totalImpuesto;
		
		System.out.println("Nombre: " + nombre + "\nSueldoBase: " + sueldoBase + "€ \nComplemento Transporte: " + transporte + 
				"\nComplemento antiguedad: " + anyooAntiguedad + "\nSueldo Bruto: " + sueldoBruto + "€ \nTotal Impuesto (Reteción): " + totalImpuesto + "€ \nSueldo Neto: " + sueldoNeto + "€");
		
		teclado.close();

	}

}
