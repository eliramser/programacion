/*
 * Objetivo: Crear un enumerado donde se guarden las notas válidas del 1 al 10 
 * Autor: Elisabeth Ramos Serón
 * Fecha: 28 de septiembre de 2026 * 
 */

package enumerados;

public class Enumerados {
	final int NOTA1 =1, NOTA2 = 2, NOTA3 = 3, NOTA4 = 4, NOTA5 = 5, NOTA6 = 6, NOTA7 = 7, NOTA8 = 8, NOTA9 = 9, NOTA10 = 10;  
	public enum NotasValidas {NOTA1,NOTA2, NOTA3, NOTA4, NOTA5, NOTA6, NOTA7, NOTA8, NOTA9,NOTA10};

	public static void main(String[] args) {
		NotasValidas notaAlumno = NotasValidas.NOTA1;
		System.out.println(notaAlumno);

	}

}
