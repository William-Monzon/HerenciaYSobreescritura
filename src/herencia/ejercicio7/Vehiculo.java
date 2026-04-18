package herencia.ejercicio7;

public class Vehiculo { // Clase padre
	private String marca;
	private int velocidad;

	public Vehiculo(String marca, int velocidad) {
		super();
		this.marca = marca;
		setVelocidad(velocidad);  // Ingreso el setter de velocidad
	}

	public String getMarca() {
		return marca;
	}

	public void setMarca(String marca) {
		this.marca = marca;
	}

	public int getVelocidad() {
		return velocidad;
	}

	public void setVelocidad(int velocidad) {  // Valido que la velocidad no sea negativa
		if(velocidad<0) {
			throw new IllegalArgumentException("Error: Velocidad negativa!");		}
		this.velocidad = velocidad;
	}
	public void mostrarInfo() {
		System.out.println("Marca: " + this.marca + "\nVelocidad: " + this.velocidad + "km/h");
	}

	@Override
	public String toString() {
		return "Vehiculo [marca=" + marca + ", velocidad=" + velocidad + "]";
	}
	
}
