package herencia.ejercicio10;

public class FacturaCredito extends Factura { // Clase hija de Factura
	private double recargo;
	private int cuotas;

	public FacturaCredito(int numero, Cliente cliente, double total, double recargo, int cuotas) {
		super(numero, cliente, total);
		this.recargo = recargo;
		this.cuotas = cuotas;
	}

	public double getRecargo() {
		return recargo;
	}

	public void setRecargo(double recargo) {
		this.recargo = recargo;
	}

	public int getCuotas() {
		return cuotas;
	}

	public void setCuotas(int cuotas) {
		this.cuotas = cuotas;
	}

	@Override
	public double calcularTotal() {  // Método abstraido de la clase padre y sobreescrito para calcular el total.
		return this.getTotal() + this.recargo;
	}

	public double calcularCuotas() { // Método para calcular el pago por cuota
		return this.calcularTotal() / this.cuotas;
	}

	@Override
	public void mostrarfactura() {  // Método abstraido de la clase padre para mostrar la factura
		System.out.println("\nFactura al Crédito No. " + this.getNumero() + "\nNombre: " + this.getCliente().getNombre() + "\nNIT: " 
			+ this.getCliente().getNit() + "\nTotal: Q" + this.getTotal() + "\nRecargo: Q" + this.recargo + "\nCobro total: Q" + this.calcularTotal() 
			+ "\nCuotas: " + this.cuotas + "\nPago por cuota: Q" + this.calcularCuotas());
	}

	@Override
	public String toString() {
		return "FacturaCredito [recargo=" + recargo + ", cuotas=" + cuotas + ", getNumero()=" + getNumero()
				+ ", getCliente()=" + getCliente() + ", getTotal()=" + getTotal() + ", toString()=" + super.toString()
				+ ", getClass()=" + getClass() + ", hashCode()=" + hashCode() + "]";
	}

}
