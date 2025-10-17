package es.upm.aled.invertircadena;

public class InvertirCadena {

	public static void main(String[] args) {
		String texto = "hola";
		System.out.println("Invertida " + invertir(texto));

	}
	public static String invertir(String str) {
		if (str.length() == 0) { //Caso base
			return "";
		}
		return invertir(str.substring(1)) + str.charAt(0); // Va construyendo al revés
	}
}
