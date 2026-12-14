package PracticaTema2;

public class Cuenta
{
    private int numeroCuenta;
    private double saldo;
    private Cliente cliente;

    public Cuenta(int numeroCuenta, double saldo, Cliente cliente)
    {
        this.numeroCuenta = numeroCuenta;
        this.saldo = saldo;
        this.cliente = cliente;
    }

    public int getNumeroCuenta()
    {
        return numeroCuenta;
    }

    public double getSaldo()
    {
        return saldo;
    }

    public Cliente getCliente()
    {
        return cliente;
    }

    public void setSaldo(double saldo)
    {
        this.saldo = saldo;
    }
}