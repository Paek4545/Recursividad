package es.upm.aled.recursion.data;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Persona {

	private String nombre;
	private List<Persona> hijos;
	
	public Persona(String nombre) {
		super();
		this.nombre = nombre;
		this.hijos = new ArrayList<>();
	}
	public String getNombre() {
		return nombre;
	}
	public List<Persona> getHijos() {
		return hijos;
	}

	public void addHijo(Persona hijo) {
		// Añado el hijo si no era hijo ya
		if (!hijos.contains(hijo)) {
			hijos.add(hijo);
		}
	}
	
	@Override
	public int hashCode() {
		return Objects.hash(nombre);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Persona other = (Persona) obj;
		return Objects.equals(nombre, other.nombre);
	}
	public String descendientes() {
		//Devuelve un String con todos los descendientes --> llamar de nuevo a descendientes()
		
		// Caso base
		if (this.hijos.size() == 0) {
			return this.nombre;
		}
		// Paso recursivo
		String misDescendientes = this.nombre + ": "; 
		for (Persona p : hijos) {
			String descendientes = p.descendientes();
			misDescendientes = misDescendientes + descendientes +  ", " ;
		}
		return misDescendientes;
	}
	public static void main(String[] args) {
		Persona ro = new Persona("Rodrigo");
		Persona no = new Persona("Nora");
		ro.addHijo(no);
		Persona af = new Persona("Afrodita");
		ro.addHijo(af);
		Persona lu = new Persona("Luis");
		no.addHijo(lu);
		Persona ra = new Persona("Ramona");
		no.addHijo(ra);
		Persona pe = new Persona("Perseo");
		af.addHijo(pe);
		Persona cr = new Persona("Cronos");
		af.addHijo(cr);
		System.out.println(ro.descendientes());
	}

}
