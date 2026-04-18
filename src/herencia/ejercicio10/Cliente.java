package herencia.ejercicio10;

public class Cliente { // Clase cliente que lo utizó como un objeto para guardar el atributo cliente de la Clase Factura
	private String nombre;
	private String nit;
	public Cliente(String nombre, String nit) {
		super();
		this.nombre = nombre;
		this.nit = nit;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public String getNit() {
		return nit;
	}
	public void setNit(String nit) {
		this.nit = nit;
	}
	@Override
	public String toString() {
		return "Cliente [nombre=" + nombre + ", nit=" + nit + "]";
	}
	
}
