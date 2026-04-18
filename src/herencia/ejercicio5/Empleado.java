package herencia.ejercicio5;

public class Empleado {  // Clase padre
	private String nombre;
	private double salario;
	public Empleado(String nombre, double salario) {
		super();
		this.nombre = nombre;
		setSalario(salario); // Ingresa el setter de salario
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public double getSalario() {
		return salario;
	}
	public void setSalario(double salario) {  // Valido el salario para que no sea negativo
		if(salario<0) {
			throw new IllegalArgumentException("Error: Salario negativo!");		}
		this.salario = salario;
	}
	public double calcularsalario() {
		return this.salario;
	}
	@Override
	public String toString() {
		return "Empleado [nombre=" + nombre + ", salario=" + salario + "]";
	}
	
	
}
