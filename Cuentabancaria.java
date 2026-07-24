public class Cuentabancaria {
    private String titular;
    private String numeroCuenta;
    private double saldo;
    
    public Cuentabancaria(String titular, String numeroCuenta, double saldo) {
        this.titular = titular;
        this.numeroCuenta = numeroCuenta;
        this.saldo = saldo;
    }

    public void depositar(double monto){
        if (monto>0){
            saldo+=monto;
            System.out.println("Se realizó el depósito. Saldo: "+saldo);
        } else {
            System.out.println("Monto inválido");
        }
    }

    public boolean retirar (double monto){
        if (monto>0 && monto<=saldo){
            saldo-=monto;
            System.out.println("Se realizó el retiro. Saldo: "+saldo);
            return true;
        } else {
            System.out.println("Monto inválido o saldo insuficiente");
            return false;
        }
    }

    public double consultarSaldo(){
        return saldo;
    }

    public String getTitular() {
        return titular;
    }
}

