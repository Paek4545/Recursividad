package es.upm.aled.recursion.backtrack;

public class Test {

	public static void main(String[] args) {
		Coordinate sitio1 = new Coordinate(4,3);
		Coordinate sitio2 = new Coordinate(4,3);
		System.out.println("¿Son iguales: " + (sitio1 == sitio2)); // == obejtos distintos en memoria
		System.out.println("¿Son iguales? " + sitio1.equals(sitio2)); // No he definidio que hace que dos coordenadas sean iguales
		
	}

}
