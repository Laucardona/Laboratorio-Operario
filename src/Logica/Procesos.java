package Logica;

public class Procesos {

    public void calcularSueldoNuevo(Operario op) {

        double sueldo = op.getSueldo();
        int antiguedad = op.getAntiguedad();

        double aumento = 0;
        double sueldoNuevo = sueldo;

        if (sueldo < 500 && antiguedad >= 10) {

            aumento = 0.20;
            sueldoNuevo = sueldo + (sueldo * aumento);

        } else if (sueldo < 500 && antiguedad < 10) {

            aumento = 0.05;
            sueldoNuevo = sueldo + (sueldo * aumento);

        } else {

            aumento = 0;
            sueldoNuevo = sueldo;

        }

        op.setAumento(aumento * 100);
        op.setSueldoNuevo(sueldoNuevo);
    }
}