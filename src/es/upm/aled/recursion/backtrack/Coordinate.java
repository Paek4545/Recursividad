package es.upm.aled.recursion.backtrack;

import java.util.Objects;

public class Coordinate {

	private int x;
	private int y;
	
	
	public Coordinate(int x, int y) {
		super();
		this.x = x;
		this.y = y;
	}


	public int getX() {
		return x;
	}


	public int getY() {
		return y;
	}


	@Override
	public int hashCode() { //
		return Objects.hash(x, y);
	}


	@Override
	public boolean equals(Object obj) {
		if (this == obj) // == : Misma dirección de memoria
			return true;
		if (obj == null) // Comprueba si el objeto que has pasado es null
			return false;
		if (this.getClass() != obj.getClass()) // Compara la clase del objeto que le pasas con mi clase
			return false;
		Coordinate other = (Coordinate) obj; // Casting --> Fuerzas al objeto a convertirse a la clase Coordinate
		return ((this.x == other.x) && (this.y == other.y)); 
	}


	@Override
	public String toString() {
		return "[x" + x + ", " + y + "]";
	}

}
