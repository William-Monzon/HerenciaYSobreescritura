package herencia.ejercicio4;

public class Bus extends Transporte { // Clase hija de Transporte
	private String ruta;

	public Bus(int capacidad, String ruta) {
		super(capacidad);
		this.ruta = ruta;
	}

	public String getRuta() {
		return ruta;
	}

	public void setRuta(String ruta) {
		this.ruta = ruta;
	}
	
	public void descripcion() {  // Método que muestra la descripción 
		System.out.println("El bus de la ruta de " + ruta + " tiene capacidad para " + this.getCapacidad() + " personas");
	}
	
	@Override
	public String toString() {
		return "Bus [ruta=" + ruta + ", getCapacidad()=" + getCapacidad() + ", toString()=" + super.toString()
				+ ", getClass()=" + getClass() + ", hashCode()=" + hashCode() + "]";
	}
	
}
