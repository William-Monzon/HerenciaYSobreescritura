package herencia.ejercicio5;

public class Gerente extends Empleado { // Clase hija de Empleado
	private double bonoAdicional;

	public Gerente(String nombre, double salario, double bonoAdicional) {
		super(nombre, salario);
		setBonoAdicional(bonoAdicional); // Se agrega el setter de bonoAdicional
	}

	public double getBonoAdicional() {
		return bonoAdicional;
	}

	public void setBonoAdicional(double bonoAdicional) { // Valido que bonoAdicional no sea negativo
		if(bonoAdicional<0) {
			throw new IllegalArgumentException("Error: Bono negativo!");
		}
		this.bonoAdicional = bonoAdicional;
	}

	@Override
	public double calcularsalario() { // Se sobreescribe el método calcular salario
		return super.calcularsalario()+ this.bonoAdicional;
	}

	@Override
	public String toString() {
		return "Gerente [bonoAdicional=" + bonoAdicional + ", getNombre()=" + getNombre() + ", getSalario()="
				+ getSalario() + ", toString()=" + super.toString() + ", getClass()=" + getClass() + ", hashCode()="
				+ hashCode() + "]";
	}

}
