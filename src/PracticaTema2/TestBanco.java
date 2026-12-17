package PracticaTema2;
/**
 * Clase principal que ejecuta las operaciones bancarias.
 */
public class TestBanco {
	/**
	 * Método principal del programa.
	 */
	public static void main(String[] args) {

		final double INGRESO_INICIAL = 100;
		final double TRANSFERENCIA = 50;
		final double PREMIO = 100;
		final double IMPUESTO = 30;

		Cliente cliente1 = new Cliente("11111111A", "Antonio Alonso", "Calle Mayor");
		Cliente cliente2 = new Cliente("22222222B", "Beatriz Benitez", "Calle Real");

		Cuenta cuentaAntonio = new Cuenta(1, INGRESO_INICIAL, cliente1);
		Cuenta cuentaBeatriz = new Cuenta(2, INGRESO_INICIAL, cliente2);

		mostrarSaldo(cuentaAntonio);
		mostrarSaldo(cuentaBeatriz);

		cuentaBeatriz.transferir(cuentaAntonio, TRANSFERENCIA);

		mostrarSaldo(cuentaAntonio);
		mostrarSaldo(cuentaBeatriz);

		cuentaAntonio.ingresar(PREMIO);

		mostrarSaldo(cuentaAntonio);

		cuentaBeatriz.retirar(IMPUESTO);

		mostrarSaldo(cuentaBeatriz);

		cuentaAntonio.transferir(cuentaBeatriz, TRANSFERENCIA);

		mostrarSaldo(cuentaAntonio);
		mostrarSaldo(cuentaBeatriz);
	}

	/**
	 * Muestra por consola el titular y el saldo de una cuenta.
	 */
	public static void mostrarSaldo(Cuenta cuenta) {
		System.out.println("La cuenta de " + cuenta.getCliente().getNombre()
				+ " tiene " + cuenta.getSaldo() + " euros.");
	}
}
