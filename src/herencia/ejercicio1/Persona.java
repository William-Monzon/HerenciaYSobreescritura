package herencia.ejercicio1;

public class Persona { // Clase padre
	private String nombre;
	private int edad;
	
	public Persona(String nombre, int edad) {
		super();
		this.nombre = nombre;
		setEdad(edad); // Se ingresa el setter de edad
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public int getEdad() {
		return edad;
	}

	public void setEdad(int edad) {  // Valido la edad de la persona para que no sea negativa o igual a 0
		if(edad<=0) {
			throw new IllegalArgumentException("Error: Edad inválida");
		}
		this.edad = edad;
	}

	public void mostrar() { // Método que muestra la información
		System.out.println("Nombre: " + nombre + "\nEdad: " + edad);
		
	}
	
	@Override
	public String toString() {
		return "Persona [nombre=" + nombre + ", edad=" + edad + "]";
	}
	
}
