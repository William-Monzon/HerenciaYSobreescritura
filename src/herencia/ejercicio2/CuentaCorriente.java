package herencia.ejercicio2;

public class CuentaCorriente extends Cuenta { // Clase hija de Cuenta
	private double tasa;

	public CuentaCorriente(double saldo, double tasa) {
		super(saldo);
		setTasa(tasa); // Se ingresa el setter de tasa ya validada
	}

	public double getTasa() {
		return tasa;
	}

	public void setTasa(double tasa) {
		if(tasa<0) {
			throw new IllegalArgumentException("Error: Tasa negativa!");
		}
		this.tasa = tasa;
	}

	@Override
	public void retirar(double monto) { // Método sobreescrito retirar que retira dinero del saldo, validando que el saldo sea mayor al monto retirado
		if (this.saldo + this.tasa >= monto) {
			super.retirar(monto);
		} else {
			System.out.println("Saldo insuficiente!");
		}
	}

	@Override
	public String toString() {
		return "CuentaCorriente [tasa=" + tasa + ", getSaldo()=" + getSaldo() + ", toString()=" + super.toString()
				+ ", getClass()=" + getClass() + ", hashCode()=" + hashCode() + "]";
	}
}
