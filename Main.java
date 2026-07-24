public class Main {
    public static void main(String[] args) {
       Cuentabancaria cuenta1 = new Cuentabancaria("Erwin", "123456789", 1000.0); 
       Cuentabancaria cuenta2 = new Cuentabancaria("Juan", "987654321", 500.0);

        cuenta1.depositar(200.0);
        cuenta2.depositar(300.0);

        if (cuenta1.retirar(150.0)) {
            System.out.println("Retiro exitoso en la cuenta de"+cuenta1.getTitular());
        }
        else {
            System.out.println("No se pudo realizar el retiro en la cuenta de "+cuenta1.getTitular());
        }

        if (cuenta2.retirar(600.0)) {
            System.out.println("Retiro exitoso en la cuenta de"+cuenta2.getTitular());
        }
        else {
            System.out.println("No se pudo realizar el retiro en la cuenta de "+cuenta2.getTitular());
        }
        
        double[] Transacciones = {100.0, 50.0, 200.0, 150.0};
        for (int i=0; i<Transacciones.length; i++){
            double monto = Transacciones[i];
            System.out.println("Transacción "+(i+1)+": "+monto);

            cuenta1.retirar(monto);  
        }
    }
}
