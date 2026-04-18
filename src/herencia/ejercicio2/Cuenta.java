package herencia.ejercicio2;

public class Cuenta {  // Clase padre
	protected double saldo;

	public Cuenta(double saldo) {
		super();
		setSaldo(saldo);  // En el constructor se ingresa el setter de saldo
	}

	public double getSaldo() {
		return saldo;
	}

	public void setSaldo(double saldo) {  // Valido que el saldo no sea negativo
		if(saldo<0) {
			throw new IllegalArgumentException("Error: Saldo negativo!");
		}
		this.saldo = saldo;
	}

	public void depositar(double monto) {
		saldo += monto;
	}

	public void retirar(double monto) {
		saldo -= monto;
	}

	@Override
	public String toString() {
		return "Cuenta [saldo=" + saldo + "]";
	}
	
}
