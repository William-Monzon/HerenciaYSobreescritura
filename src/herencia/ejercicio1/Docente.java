package herencia.ejercicio1;

public class Docente extends Persona { // Clase hija
	private String especialidad;

	public Docente(String nombre, int edad, String especialidad) {
		super(nombre, edad);
		this.especialidad = especialidad;
	}

	public String getEspecialidad() {
		return especialidad;
	}

	public void setEspecialidad(String especialidad) {
		this.especialidad = especialidad;
	}

	
	
	@Override
	public void mostrar() {  // Método sobreescrito que muestra la información del Docente agregando la especialidad
		System.out.println("\nDocente\n" + "Nombre: " + this.getNombre() + "\nEdad: " + this.getEdad() + "\nEspecialidad: " + this.getEspecialidad());
	}

	@Override
	public String toString() {
		return "Docente [especialidad=" + especialidad + ", getNombre()=" + getNombre() + ", getEdad()=" + getEdad()
				+ ", toString()=" + super.toString() + ", getClass()=" + getClass() + ", hashCode()=" + hashCode()
				+ "]";
	}

}
