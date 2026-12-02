package metodos;

public class OperacionesMatematicas {
	
	public static void main(String[] args) {
	
		int resultado = suma(3,5);
		int resultadoTres = sumaTresNumeros(3,5,4);
		System.out.println("La suma es: " + resultado);
		System.out.println("La suma es: " + resultadoTres);

	}

	//Metodo que suma dos numeros
	public static int suma(int numero1, int numero2) {
		int resultado;
		resultado = numero1+numero2;
		return resultado;
	}
	
	//Metodo que suma tres numeros
	public static int sumaTresNumeros(int numero1, int numero2, int numero3) {
		int resultado;
		resultado = suma(numero1,numero2);
		resultado = suma(resultado, numero3);
		return resultado;
	
	}
}
