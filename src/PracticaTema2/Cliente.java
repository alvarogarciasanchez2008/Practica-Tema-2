
package PracticaTema2;

/**
 * Clase que almacena los datos personales de un cliente del banco.
 */
public class Cliente {

	String dni;
	String nombre;
	String direccion;

	/**
	 * Constructor que inicializa los datos del cliente.
	 */
	public Cliente(String dni, String nombre, String direccion) {
		this.dni = dni;
		this.nombre = nombre;
		this.direccion = direccion;
	}

	/**
	 * Devuelve el DNI del cliente.
	 */
	public String getDni() {
		return dni;
	}

	/**
	 * Devuelve el nombre del cliente.
	 */
	public String getNombre() {
		return nombre;
	}

	/**
	 * Devuelve la dirección del cliente.
	 */
	public String getDireccion() {
		return direccion;
	}
}
