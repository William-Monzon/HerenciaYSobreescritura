package herencia.ejercicio10;

public abstract class Factura { // Clase padre con el modificador abstract
	private int numero;
	private Cliente cliente;  // El atributo cliente lo declaro de tipo cliente, este tipo es de la clase Cliente que contiene el nombre y nit
	private double total;
	public Factura(int numero, Cliente cliente, double total) {
		super();
		this.numero = numero;
		this.cliente = cliente;
		setTotal(total); // Setter con el total
	}
	public int getNumero() {
		return numero;
	}
	public void setNumero(int numero) {
		this.numero = numero;
	}
	public Cliente getCliente() {
		return cliente;
	}
	public void setCliente(Cliente cliente) {
		this.cliente = cliente;
	}
	public double getTotal() {
		return total;
	}
	public void setTotal(double total) { // Valido que el total no sea negativo
		if(total<0) {
			throw new IllegalArgumentException("\nError: Factura inválida!");
		}
		this.total = total;
	}
	
	public abstract double calcularTotal(); // Método con modificador abstract porque no todos los cálculos de facturas son iguales, pero todas calculan un total.
	
	public abstract void mostrarfactura(); //Método con abstract para mostrar la factura.
	
	@Override
	public String toString() {
		return "Factura [numero=" + numero + ", cliente=" + cliente + ", total=" + total + "]";
	}
	
	
	
}
