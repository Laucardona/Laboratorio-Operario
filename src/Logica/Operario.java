package Logica;

public class Operario {

    private String documento;
    private String nombre;
    private double sueldo;
    private int antiguedad;

    private double aumento;
    private double sueldoNuevo;

    public String getDocumento() {
        return documento;
    }

    public void setDocumento(String documento) {
        this.documento = documento;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getSueldo() {
        return sueldo;
    }

    public void setSueldo(double sueldo) {
        this.sueldo = sueldo;
    }

    public int getAntiguedad() {
        return antiguedad;
    }

    public void setAntiguedad(int antiguedad) {
        this.antiguedad = antiguedad;
    }

    public double getAumento() {
        return aumento;
    }

    public void setAumento(double aumento) {
        this.aumento = aumento;
    }

    public double getSueldoNuevo() {
        return sueldoNuevo;
    }

    public void setSueldoNuevo(double sueldoNuevo) {
        this.sueldoNuevo = sueldoNuevo;
    }

    @Override
    public String toString() {
        return "Documento: " + documento +
               " Nombre: " + nombre +
               " Sueldo: " + sueldo +
               " Antiguedad: " + antiguedad +
               " Aumento: " + aumento +
               " Sueldo Nuevo: " + sueldoNuevo;
    }
}