import java.util.Scanner;

public class metodos {
    Scanner sc = new Scanner(System.in);

    public objVehiculo [] LlenarRegistros(objVehiculo[] r)
    {
        for (int i = 0; i < r.length; i++) {
            objVehiculo  o = new objVehiculo(); //nombre del objeto "o"
            System.out.println("ingrese la marca: ");
            o.setMarca(sc.nextLine());
            System.out.println("Ingrese el tipo de vehiculo: ");
            o.setTipo(sc.nextLine());
            System.out.println("Ingrese el cilindraje: ");
            o.setCilindraje(sc.nextInt());
            
            if (o.getCilindraje() > 900 && o.getCilindraje() <1700) {
                o.setPagoant(150000);
            }
            else if (o.getCilindraje() >1700 && o.getCilindraje() < 2000) {
                o.setPagoant(200000);
            }
            else{
                o.setPagoant(250000);
            }
            o.setNumcelda(i+1);
            r[i]=o;
            sc.nextLine();
        }
        return r;
    }

    public objVehiculo [] Calcularpago (objVehiculo[] r)
    {
        for (int i = 0; i < r.length; i++) {
            r[i].setPagoact(r[i].getPagoant()*.23 + r[i].getPagoant());
        }
        return r;
    }
    
    public void mostrarRegistros (objVehiculo[] r)
    {
        for (int i = 0; i < r.length; i++) {
            System.out.println("Marca:" + r[i].getMarca() + "\n" + "Tipo: " + r[i].getTipo() + "\n" + "Cilindraje: " + r[i].getCilindraje()+ "\n" + "Pago Anterior: " + r[i].getPagoant() + "\n" + "Pago Actual: " + r[i].getPagoact());
            System.out.println("=========================================");
        }
    }
}
