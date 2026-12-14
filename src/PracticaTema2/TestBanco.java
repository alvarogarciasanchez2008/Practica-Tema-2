package PracticaTema2;

public class TestBanco
{
    public static void main(String[] args)
    {
        // Antonio y Beatriz se hacen clientes del banco
        Cliente antonio = new Cliente("123456789Z", "Antonio Alonso", "Av. Pueblo Saharaui, s/n");

        Cliente beatriz = new Cliente("987654321A", "Beatriz Benítez","Calle Sol, 4");
        // Las cuentas nuevas tienen 100 euros
        Cuenta cuentaAntonio = new Cuenta(48151, 100, antonio);
        Cuenta cuentaBeatriz = new Cuenta(62342, 100, beatriz);

        // Consultan el saldo inicial
        System.out.println("La cuenta de " + cuentaAntonio.getCliente().getNombre() + " tiene " + cuentaAntonio.getSaldo() + " euros.");

        System.out.println("La cuenta de " + cuentaBeatriz.getCliente().getNombre() + " tiene " + cuentaBeatriz.getSaldo() + " euros.");

        // Beatriz transfiere 50 euros a Antonio
        cuentaBeatriz.setSaldo(cuentaBeatriz.getSaldo() - 50);
        cuentaAntonio.setSaldo(cuentaAntonio.getSaldo() + 50);

        // Vuelven a consultar el saldo
        System.out.println("La cuenta de " + cuentaAntonio.getCliente().getNombre() + " tiene " + cuentaAntonio.getSaldo() + " euros.");

        System.out.println("La cuenta de " + cuentaBeatriz.getCliente().getNombre() + " tiene " + cuentaBeatriz.getSaldo() + " euros.");

        // Antonio gana 100 euros en una rifa
        cuentaAntonio.setSaldo(cuentaAntonio.getSaldo() + 100);

        // Beatriz paga 30 euros a Hacienda
        cuentaBeatriz.setSaldo(cuentaBeatriz.getSaldo() - 30);

        // Consultan de nuevo el saldo
        System.out.println("La cuenta de " + cuentaAntonio.getCliente().getNombre() + " tiene " + cuentaAntonio.getSaldo() + " euros.");

        System.out.println("La cuenta de " + cuentaBeatriz.getCliente().getNombre() + " tiene " + cuentaBeatriz.getSaldo() + " euros.");

        // Antonio devuelve los 50 euros a Beatriz
        cuentaAntonio.setSaldo(cuentaAntonio.getSaldo() - 50);
        cuentaBeatriz.setSaldo(cuentaBeatriz.getSaldo() + 50);

        // Consultan el saldo final
        System.out.println("La cuenta de " + cuentaAntonio.getCliente().getNombre() + " tiene " + cuentaAntonio.getSaldo() + " euros.");

        System.out.println("La cuenta de " + cuentaBeatriz.getCliente().getNombre() + " tiene " + cuentaBeatriz.getSaldo() + " euros.");
    }
}