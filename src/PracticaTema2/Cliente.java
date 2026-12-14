package PracticaTema2;

public class Cliente
{
    String dni;
    String nombre;
    String direccion;

    public Cliente(String dni, String nombre, String direccion)
    {
        this.dni = dni;
        this.nombre = nombre;
        this.direccion = direccion;
    }

    public String getDni()
    {
        return dni;
    }

    public String getNombre()
    {
        return nombre;
    }

    public String getDireccion()
    {
        return direccion;
    }
}