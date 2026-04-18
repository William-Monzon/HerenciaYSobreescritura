package herencia.ejercicio9;

public class Libro { // Clase padre
	private String titulo;
	private String autor;
	public Libro(String titulo, String autor) {
		super();
		this.titulo = titulo;
		this.autor = autor;
	}
	public String getTitulo() {
		return titulo;
	}
	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}
	public String getAutor() {
		return autor;
	}
	public void setAutor(String autor) {
		this.autor = autor;
	}
	public void mostrarInfo() { // Método que muestra la información del libro
		System.out.println("Titulo: " + this.titulo + "\nAutor: " + this.autor);
	}
	
	@Override
	public String toString() {
		return "Libro [titulo=" + titulo + ", autor=" + autor + "]";
	}
	
}
