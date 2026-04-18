package herencia.ejercicio3;

import java.time.LocalDate;  // Importo LocalDate para poder utilizar el tipo de variable LocalDate

public class ProductoPerecedero extends Producto{ // Clase hija de Producto
	private LocalDate fechaVencimiento; // Variable de tipo LocalDate que representa la fecha local

	public ProductoPerecedero(int codigo, String nombre, double precio, int stock, LocalDate fechaVencimiento) {
		super(codigo, nombre, precio, stock);
		this.fechaVencimiento = fechaVencimiento;
	}

	public LocalDate getFechaVencimiento() {
		return fechaVencimiento;
	}

	public void setFechaVencimiento(LocalDate fechaVencimiento) {
		this.fechaVencimiento = fechaVencimiento;
	}

	public boolean estaVencido() { // Método que retorna true si la fecha actual es después de la fecha de vencimiento, de lo contrario devuelve false
		LocalDate hoy = LocalDate.now(); // Guarda la fecha actual con .now()
		return fechaVencimiento.isBefore(hoy);
	}
	
	@Override
	public String toString() {
		return "ProductoPerecedero [fechaVencimiento=" + fechaVencimiento + ", getCodigo()=" + getCodigo()
				+ ", getNombre()=" + getNombre() + ", getPrecio()=" + getPrecio() + ", getStock()=" + getStock()
				+ ", getClass()=" + getClass() + ", hashCode()=" + hashCode() + ", toString()=" + super.toString()
				+ "]";
	}
	
	
}
