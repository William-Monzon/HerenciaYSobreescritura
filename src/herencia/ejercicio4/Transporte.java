package herencia.ejercicio4;

public class Transporte {  //Clase padre
	private int capacidad;

	public Transporte(int capacidad) {
		super();
		setCapacidad(capacidad);
	}

	public int getCapacidad() {
		return capacidad;
	}

	public void setCapacidad(int capacidad) { // Válido la que la capacidad no sea negativa
		if(capacidad<0) {
			throw new IllegalArgumentException("Error: Capacidad negativa!");
		}
		this.capacidad = capacidad;
	}

	@Override
	public String toString() {
		return "Transporte [capacidad=" + capacidad + "]";
	}
	
	
}
