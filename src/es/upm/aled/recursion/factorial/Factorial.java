package es.upm.aled.recursion.factorial;

public class Factorial {

	public static void main(String[] args) {
		int resultado = factorial(5);
		System.out.println(resultado);

	}
	public static int factorial(int n) {
		if (n <= 1) {
		return 1;
		}
		return n*factorial(n-1); // Lamada recursiva
	}
}
