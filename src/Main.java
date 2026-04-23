import modelo.CuentaBancaria;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<CuentaBancaria> cuentas = new ArrayList<>();

        int opcion;

        do {
            System.out.println("\n--- MENU ---");
            System.out.println("1. Crear cuenta");
            System.out.println("2. Depositar");
            System.out.println("3. Retirar");
            System.out.println("4. Transferir");
            System.out.println("5. Ver historial");
            System.out.println("6. Salir");

            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {

                case 1:
                    System.out.print("Nombre: ");
                    String nombre = sc.nextLine();

                    System.out.print("Numero de cuenta: ");
                    String numCuenta = sc.nextLine();

                    System.out.print("Saldo inicial: ");
                    double saldo = sc.nextDouble();

                    cuentas.add(new CuentaBancaria(nombre, numCuenta, saldo));
                    System.out.println("Cuenta creada.");
                    break;

                case 2:
                    CuentaBancaria cuentaDep = buscarCuenta(cuentas, sc);
                    if (cuentaDep != null) {
                        System.out.print("Monto: ");
                        double monto = sc.nextDouble();
                        cuentaDep.depositar(monto);
                    }
                    break;

                case 3:
                    CuentaBancaria cuentaRet = buscarCuenta(cuentas, sc);
                    if (cuentaRet != null) {
                        System.out.print("Monto: ");
                        double monto = sc.nextDouble();
                        cuentaRet.retirar(monto);
                    }
                    break;

                case 4:
                    System.out.println("Cuenta origen:");
                    CuentaBancaria origen = buscarCuenta(cuentas, sc);

                    System.out.println("Cuenta destino:");
                    CuentaBancaria destino = buscarCuenta(cuentas, sc);

                    if (origen != null && destino != null) {
                        System.out.print("Monto: ");
                        double monto = sc.nextDouble();
                        origen.transferir(destino, monto);
                    }
                    break;

                case 5:
                    CuentaBancaria cuentaHist = buscarCuenta(cuentas, sc);
                    if (cuentaHist != null) {
                        cuentaHist.mostrarHistorial();
                    }
                    break;

                case 6:
                    System.out.println("Saliendo...");
                    break;
            }

        } while (opcion != 6);
    }

    public static CuentaBancaria buscarCuenta(ArrayList<CuentaBancaria> cuentas, Scanner sc) {
        System.out.print("Ingrese numero de cuenta: ");
        String num = sc.nextLine();

        for (CuentaBancaria c : cuentas) {
            if (c.getNumeroCuenta().equals(num)) {
                return c;
            }
        }

        System.out.println("Cuenta no encontrada.");
        return null;
    }
}