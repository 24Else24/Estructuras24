import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        System.out.println("Vamos a sumar 2 numeros");

        int n1=0, n2=0;
        Scanner sc = new Scanner(System.in);
        System.out.println("Ingrese el numero 1: ");
        n1 = sc.nextInt();
        System.out.println("Ingrese el numero 2: ");
        n2 =sc.nextInt();
        System.out.println(sumaNumeros(n1, n2));
    }

    public static int sumaNumeros (int n1, int n2){
        return n1+n2;
    }
}
