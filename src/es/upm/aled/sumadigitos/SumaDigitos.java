package es.upm.aled.sumadigitos;

public class SumaDigitos {

	public static void main(String[] args) {
		int numero = 1234;
		System.out.println(sumaDigitos(numero));

	}
	public static int sumaDigitos(int n) {
		if (n ==0) { //Caso base
			return 0;
		}
		return (n%10) + sumaDigitos(n/10); // Último dígito + recursión
	}
}
