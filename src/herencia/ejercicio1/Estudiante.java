package herencia.ejercicio1;

public class Estudiante extends Persona {  // Clase hija usando extends para venir de la clase padre "Persona"
	private String carnet;

	public Estudiante(String nombre, int edad, String carnet) {
		super(nombre, edad);
		this.carnet = carnet;
	}

	public String getCarnet() {
		return carnet;
	}

	public void setCarnet(String carnet) {
		this.carnet = carnet;
	}

	
	
	@Override
	public void mostrar() {  // Método sobreescrito en donde agrego el carnet del estudiante para mostrar
		System.out.println("\nEstudiante\n" + "Nombre: " + this.getNombre() + "\nEdad: " + this.getEdad() + "\nCarnet: " + this.getCarnet());
	}

	@Override
	public String toString() {
		return "Estudiante [carnet=" + carnet + ", getNombre()=" + getNombre() + ", getEdad()=" + getEdad()
				+ ", toString()=" + super.toString() + ", getClass()=" + getClass() + ", hashCode()=" + hashCode()
				+ "]";
	}

}
