// Clase de prueba
public class TestCuentaBancaria {
    public static void main(String[] args) {
        // Creamos dos cuentas y las mostramos
        CuentaBancaria cuentaMaria= new CuentaBancaria("María", 100.05);
        CuentaBancaria cuentaCarlos= new CuentaBancaria("Carlitos",2002.0);
        System.out.println(cuentaMaria);
        System.out.println(cuentaCarlos);
        // Cambiamos el titular de la cuenta de Carlos y la mostramos otra vez
        cuentaCarlos.setTitular("Carlos");
        System.out.println(cuentaCarlos);
        // Retiramos 200 de la cuenta de Carlos (se puede porque tiene más saldo)
        cuentaCarlos.retirar(200);
        System.out.println(cuentaCarlos);
        // Ingresamos 300 en la cuenta de María
        cuentaMaria.ingresar(300);
        System.out.println(cuentaMaria);
    }
}
