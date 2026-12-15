package PracticaTema2;

public class Cuenta {

	int numeroCuenta;
	double saldo;
	Cliente cliente;

	public Cuenta(int numeroCuenta, double saldo, Cliente cliente) {
		this.numeroCuenta = numeroCuenta;
		this.saldo = saldo;
		this.cliente = cliente;
	}

	public int getNumeroCuenta() {
		return numeroCuenta;
	}

	public double getSaldo() {
		return saldo;
	}

	public void setSaldo(double saldo) {
		this.saldo = saldo;
	}

	public Cliente getCliente() {
		return cliente;
	}

	public void ingresar(double cantidad) {
		saldo = saldo + cantidad;
	}

	public void retirar(double cantidad) {
		saldo = saldo - cantidad;
	}

	public void transferir(Cuenta destino, double cantidad) {
		retirar(cantidad);
		destino.ingresar(cantidad);
	}
}