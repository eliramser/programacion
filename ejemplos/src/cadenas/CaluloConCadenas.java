package cadenas;

public class CaluloConCadenas {

	public static void main(String[] args) {
		
		//1. charAt(int index)
		//Devuelve el carácter que está en una posición concreta (empieza en 0).
		
		String nombre = "José";
		char letra = nombre.charAt(0);   // 'J'
		char letra2 = nombre.charAt(2);  // 's'
		
		//2. substring(int inicio) y substring(int inicio, int fin)
		//Devuelve una parte de la cadena.
		//substring(inicio) → desde esa posición hasta el final.
		//substring(inicio, fin) → desde inicio hasta fin-1 (el final no se incluye).
		
		String texto = "Programación";
		String parte1 = texto.substring(0, 7);   // "Program"
		String parte2 = texto.substring(7);      // "ación"
		String parte3 = texto.substring(3, 6);   // "gra"
		
		// 3. length()
		//Devuelve el número de caracteres de la cadena.
		String palabra = "Hola";
		int longitud = palabra.length();   // 4
		
		// 4. toUpperCase() y toLowerCase()
		//Pasa toda la cadena a mayúsculas o minúsculas.
		//String nombre = "maría";
		String mayus = nombre.toUpperCase();   // "MARÍA"
		String minus = "JUAN".toLowerCase();   // "juan"
	
		//5. equals() e equalsIgnoreCase()
		//Comparan si dos cadenas son iguales (nunca uses == con Strings).
		String a = "Hola";
		String b = "hola";
		boolean iguales = a.equals(b);              // false
		boolean igualesIgnorando = a.equalsIgnoreCase(b);  // true
		
		//6.indexOf(String texto) y lastIndexOf()
		//Devuelve la posición donde aparece un texto (o -1 si no está).
		
		String frase = "Hola mundo";
		int pos = frase.indexOf("mundo");     // 5
		int pos2 = frase.indexOf("x");        // -1
		
		//7. trim()
		//Quita los espacios del principio y del final.
		
	//	String texto = "   Hola   ";
		String limpio = texto.trim();   // "Hola"
		
		//8. replace(char antiguo, char nuevo) o replace(String, String)
		//Sustituye caracteres o textos.
		
		//String texto = "casa";
		String nueva = texto.replace('a', 'o');   // "coso"
		
		//9. ejemplo combinado
		String dni = "12345678A";
		//char letra = dni.charAt(dni.length() - 1);          // 'A'
		String numeros = dni.substring(0, 8);               // "12345678"
		System.out.println("Números: " + numeros + " Letra: " + letra);
		

	}

}
