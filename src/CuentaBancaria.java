// Clase CuentaBancaria
// El saldo no tiene setter: solo cambia con ingresar() y retirar()
public class CuentaBancaria {
    // Atributos privados (aquí el saldo se llama saldoInicial y guarda el saldo actual de la cuenta)
    private String titular;
    private double saldoInicial;

    // Constructor: comprueba que los datos sean válidos antes de guardarlos
    public CuentaBancaria(String titular, double saldoInicial) {
        // El titular no puede ser nulo ni estar vacío
        if(titular==null || titular.trim().isEmpty()){
            throw new IllegalArgumentException("El titular no puede ser nulo ni estar vacio,");
        }

        // El saldo inicial no puede ser negativo
        if(saldoInicial<0){
            throw new IllegalArgumentException("El saldo debe ser mayor o igual que cero.");
        }
        // Si los dos datos son válidos, se guardan
        this.titular = titular;
        this.saldoInicial = saldoInicial;
    }

    // Getters: devuelven el titular y el saldo
    public String getTitular() {
        return titular;
    }

    public double getSaldoInicial() {
        return saldoInicial;
    }

    // Setter del titular (no hay setter del saldo)
    public void setTitular(String titular) {
        this.titular = titular;
    }

    // retirar(): quita dinero del saldo
    public void retirar(double cantidad){
        // La cantidad tiene que ser mayor que 0
        if(cantidad<=0){
            throw new IllegalArgumentException("La cantidad no puede ser negativa.");

        }

        // No se puede retirar más dinero del que hay en la cuenta
        if(cantidad>saldoInicial){
            throw new IllegalArgumentException("La cantidad a retirar no puede superrar el saldo.");
        }

        // Si todo es correcto, se resta la cantidad al saldo
        saldoInicial-=cantidad;
    }

    // ingresar(): añade dinero al saldo
    public void ingresar(double cantidad){
        // La cantidad tiene que ser mayor que 0
        if(cantidad<=0){
            throw new IllegalArgumentException("Debes ingresar una cantidad mayor que cero.");
        }
        // Si es correcta, se suma la cantidad al saldo
        saldoInicial+=cantidad;
    }

    // toString(): devuelve los datos de la cuenta en forma de texto
    @Override

    public String toString() {
        return "CuentaBancaria{" +
                "titular='" + titular + '\'' +
                ", saldoInicial=" + saldoInicial +
                '}';
    }
}
