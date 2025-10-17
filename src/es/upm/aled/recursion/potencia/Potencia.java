package es.upm.aled.recursion.potencia;

public class Potencia {

	public static void main(String[] args) {
		int resultado = potencia(2,5);
		System.out.println(resultado);

	}
	public static int potencia(int base, int exp) {
		if (exp == 0) { //Caso base
			return 1;
		}
		return base * potencia(base, exp-1);
	}
}
