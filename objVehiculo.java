public class objVehiculo {
    private String Marca;
    private String Tipo;
    private int Cilindraje;
    private double Pagoant;
    private double Pagoact;
    private int Numcelda;
    
    public objVehiculo(String marca, String tipo, int cilindraje, double pagoant, double pagoact, int numcelda) {
        Marca = marca;
        Tipo = tipo;
        Cilindraje = cilindraje;
        Pagoant = pagoant;
        Pagoact = pagoact;
        Numcelda = numcelda;
    }

    public objVehiculo() {
    }

    public String getMarca() {
        return Marca;
    }

    public void setMarca(String marca) {
        Marca = marca;
    }

    public String getTipo() {
        return Tipo;
    }

    public void setTipo(String tipo) {
        Tipo = tipo;
    }

    public int getCilindraje() {
        return Cilindraje;
    }

    public void setCilindraje(int cilindraje) {
        Cilindraje = cilindraje;
    }

    public double getPagoant() {
        return Pagoant;
    }

    public void setPagoant(double pagoant) {
        Pagoant = pagoant;
    }

    public double getPagoact() {
        return Pagoact;
    }

    public void setPagoact(double pagoact) {
        Pagoact = pagoact;
    }

    public int getNumcelda() {
        return Numcelda;
    }

    public void setNumcelda(int numcelda) {
        Numcelda = numcelda;
    }

    
}
