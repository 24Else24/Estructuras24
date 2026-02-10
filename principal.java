import java.util.Scanner;

public class principal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        metodos m = new metodos();
        System.out.println("Ingrese la dimension del parqueadero: ");
        int n = sc.nextInt();
        objVehiculo[] r = new objVehiculo[n];
        r = m.LlenarRegistros(r);
        r = m.Calcularpago(r);
        m.mostrarRegistros(r);
    }
}
