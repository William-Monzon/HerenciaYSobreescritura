package herencia.ejercicio9;

public class LibroDigital extends Libro { // Clase hija de Libro
	private int tamaño;

	public LibroDigital(String titulo, String autor, int tamaño) {
		super(titulo, autor);
		setTamaño(tamaño);  // Se ingresa el setter de tamaño
	}

	public int getTamaño() {
		return tamaño;
	}

	public void setTamaño(int tamaño) { // Se valida el tamaño para que no sea negativa
		if(tamaño < 0) {
			throw new IllegalArgumentException("Error: El tamaño es negativo!");		
		}
		this.tamaño = tamaño;
	}

	@Override
	public void mostrarInfo() { // Se sobreescribe el método mostrarInfo() y se ingresa información adicional.
		super.mostrarInfo();
		System.out.println("Tamaño: " + this.tamaño + "MB");
	}

	@Override
	public String toString() {
		return "LibroDigital [tamaño=" + tamaño + ", getTitulo()=" + getTitulo() + ", getAutor()=" + getAutor()
				+ ", toString()=" + super.toString() + ", getClass()=" + getClass() + ", hashCode()=" + hashCode()
				+ "]";
	}
	
}
