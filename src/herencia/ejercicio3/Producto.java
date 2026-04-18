package herencia.ejercicio3;

public class Producto { // Clase padre
	private int codigo;
	private String nombre;
	private double precio;
	private int stock;
	public Producto(int codigo, String nombre, double precio, int stock) {
		super();
		this.codigo = codigo;
		this.nombre = nombre;
		setPrecio(precio); // Ingreso setter de precio
		setStock(stock); // Ingreso setter de stock
	}
	public Producto() {
		super();
	}
	public int getCodigo() {
		return codigo;
	}
	public void setCodigo(int codigo) {
		this.codigo = codigo;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nobre) {
		this.nombre = nobre;
	}
	public double getPrecio() {
		return precio;
	}
	public void setPrecio(double precio) {  //Valido que el precio no sea negativo
		if(precio<0) {
			throw new IllegalArgumentException("\nError: El precio no puede ser 0!");
		}
		this.precio = precio;
	}
	public int getStock() {
		return stock;
	}
	public void setStock(int stock) {  // Valido que el stock no sea negativo o igual a 0
		if(stock<=0) {
			throw new IllegalArgumentException("Error: No hay productos!");
		}
		this.stock = stock;
	}
	public int vender(int cantidad) {
		if (stock<cantidad) {
			throw new IllegalArgumentException("Error: No hay suficientes productos!");		
		}
		return stock -= cantidad;
	}
}
