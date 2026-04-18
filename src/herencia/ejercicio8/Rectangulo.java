package herencia.ejercicio8;

public class Rectangulo extends Figura {
	private double base;
	private double altura;

	public Rectangulo(double base, double altura) { //Clase hija de Figura
		super();
		setBase(base);  // Ingreso el setter del base
		setAltura(altura);  // Ingreso el setter de altura
	}

	public double getBase() {
		return base;
	}

	public void setBase(double base) {  // Valido que la base no sea negativa 
		if(base<0) {
			throw new IllegalArgumentException("Error: Base negativa!");
		}
		this.base = base;
	}

	public double getAltura() {
		return altura;
	}

	public void setAltura(double altura) { // Valido que la altura no sea negativa
		if(altura<0) {
			throw new IllegalArgumentException("Error: Altura negativa!");
		}
		this.altura = altura;
	}

	@Override
	public double calcularArea() {  // Abstraigo el métodod y lo sobrescribo para que me retorne el área del rectangulo
		return this.base * this.altura;
	}

	@Override
	public String toString() {
		return "Rectangulo [base=" + base + ", altura=" + altura + "]";
	}

}
