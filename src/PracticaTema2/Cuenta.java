package PracticaTema2;
/**
 * Clase que representa una cuenta bancaria y permite realizar operaciones.
 */
public class Cuenta {
	int numeroCuenta;
	double saldo;
	Cliente cliente;
	/**
	 * Constructor que inicializa una cuenta bancaria.
	 */
	public Cuenta(int numeroCuenta, double saldo, Cliente cliente) {
		this.numeroCuenta = numeroCuenta;
		this.saldo = saldo;
		this.cliente = cliente;
	}
	/**
	 * Devuelve el número de cuenta.
	 */
	public int getNumeroCuenta() {
		return numeroCuenta;
	}
	/**
	 * Devuelve el saldo actual.
	 */
	public double getSaldo() {
		return saldo;
	}

	/**
	 * Modifica el saldo de la cuenta.
	 */
	public void setSaldo(double saldo) {
		this.saldo = saldo;
	}

	/**
	 * Devuelve el titular de la cuenta.
	 */
	public Cliente getCliente() {
		return cliente;
	}
	/**
	 * Añade dinero al saldo de la cuenta.
	 */
	public void ingresar(double cantidad) {
		saldo = saldo + cantidad;
	}
	/**
	 * Resta dinero del saldo de la cuenta.
	 */
	public void retirar(double cantidad) {
		saldo = saldo - cantidad;
	}
	/**
	 * Transfiere dinero desde esta cuenta a otra.
	 */
	public void transferir(Cuenta destino, double cantidad) {
		retirar(cantidad);
		destino.ingresar(cantidad);
	}
}
