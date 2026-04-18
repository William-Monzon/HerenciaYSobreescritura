package herencia.ejercicio8;

public class Circulo extends Figura{  // Clase hija de Figura
	private double radio;

	public Circulo(double radio) {
		super();
		setRadio(radio);  // Ingresa el setter de radio
	}

	public double getRadio() {
		return radio;
	}

	public void setRadio(double radio) {  // Valida que el radio no sea negativo
		if (radio<0) {
			throw new IllegalArgumentException("Error: Radio negativo!");
		}
		this.radio = radio;
	}

	@Override
	public double calcularArea() { // Sobrescribo el método que abstraje de la clase Figura
		return Math.PI*Math.pow(this.radio, 2);  // Con la operación Math.Pi ingrso el numero pi y con el Math.pw() elevo el radio al cuadrado y retorno el resultado
	}

	@Override
	public String toString() {
		return "Circulo [radio=" + radio + "]";
	}
	
	
}
