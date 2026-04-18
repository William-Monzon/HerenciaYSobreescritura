package herencia.ejercicio10;

public class FacturaContado extends Factura {  // Clase hija de Factura
	private double descuento;

	public FacturaContado(int numero, Cliente cliente, double total, double descuento) {
		super(numero, cliente, total);
		this.descuento = descuento;
	}

	public double getDescuento() {
		return descuento;
	}

	public void setDescuento(double descuento) {
		this.descuento = descuento;
	}

	@Override
	public double calcularTotal() {  // Método abstraido de la clase padre y sobreescrito para hacer el cálculo total.
		return this.getTotal() - this.descuento;
	}

	@Override
	public void mostrarfactura() { // Método abstraido de la clase padre y sobrescrito para mostrar la factura
		try {
			System.out.println("\nFactura al Contado No. " + this.getNumero() + "\nNombre: " + this.getCliente().getNombre() + "\nNIT: " 
					+ this.getCliente().getNit() + "\nTotal: Q" + this.getTotal() + "\nDescuento: Q" + this.descuento + "\nCobro total: Q" + this.calcularTotal());
		} catch(IllegalArgumentException e) {
			System.out.println(e.getMessage());
		}

	}

	@Override
	public String toString() {
		return "FacturaContado [descuento=" + descuento + ", getNumero()=" + getNumero() + ", getCliente()="
				+ getCliente() + ", getTotal()=" + getTotal() + ", toString()=" + super.toString() + ", getClass()="
				+ getClass() + ", hashCode()=" + hashCode() + "]";
	}

}
