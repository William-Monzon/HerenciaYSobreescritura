package herencia.ejercicio7;

public class Moto extends Vehiculo { // Clase hija de Vehiculo
	private int cilindrada;

	public Moto(String marca, int velocidad, int cilindrada) {
		super(marca, velocidad);
		this.cilindrada = cilindrada;
	}

	public int getCilindrada() {
		return cilindrada;
	}

	public void setCilindrada(int cilindrada) {
		this.cilindrada = cilindrada;
	}

	@Override
	public void mostrarInfo() { // Método sobreescrito que muestra la información de la moto
		super.mostrarInfo();
		System.out.println("Cilindrada: " + this.cilindrada + "cc");
	}

	@Override
	public String toString() {
		return "Moto [cilindrada=" + cilindrada + ", getMarca()=" + getMarca() + ", getVelocidad()=" + getVelocidad()
				+ ", toString()=" + super.toString() + ", getClass()=" + getClass() + ", hashCode()=" + hashCode()
				+ "]";
	}

}
