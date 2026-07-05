import javax.swing.JOptionPane;

public class Main
{
    public static void main(String[] args)
    {
        //declaracion
        String valor1, valor2, valor3;
        double capacitor1, capacitor2, capacitor3;

        //entrada
        valor1 = JOptionPane.showInputDialog("Ingrese el valor del capacitor 1 (uF)");
        valor2 = JOptionPane.showInputDialog("Ingrese el valor del capacitor 2 (uF)");
        valor3 = JOptionPane.showInputDialog("Ingrese el valor del capacitor 3 (uF)");

        //filtro null
        if (valor1.isEmpty() || valor2.isEmpty() || valor3.isEmpty())
        {
            System.out.println("No se ingreso un dato en uno o varios capacitadores");
            System.exit(0);
        }

        //conversion
        capacitor1 = Double.parseDouble(valor1);
        capacitor2 = Double.parseDouble(valor2);
        capacitor3 = Double.parseDouble(valor3);

        //filtro de negativo o 0
        if (capacitor1 <= 0 || capacitor2 <= 0 || capacitor3 <= 0)
        {
            System.out.println("No se ingreso un valor apropiado");
            System.exit(0);
        }

        //confirmacion de valores
        System.out.println(String.format("El resultado es: %.2f uF", capacitor1));
        System.out.println(String.format("El resultado es: %.2f uF", capacitor2));
        System.out.println(String.format("El resultado es: %.2f uF", capacitor3));

        //calculo
        double serie = calcularSerie(capacitor1, capacitor2, capacitor3);
        double paralelo = calcularParalelo(capacitor1, capacitor2, capacitor3);

        //salida
        System.out.println(String.format("Capacitor equivalente en serie: %.2f uF", serie));
        System.out.println(String.format("Capacitor equivalente en paralelo: %.2f uF", paralelo));
    }

    public static double calcularSerie(double c1, double c2, double c3)
    {
        return 1 / ((1 / c1) + (1 / c2) + (1 / c3));
    }

    public static double calcularParalelo(double c1, double c2, double c3)
    {
        return c1 + c2 + c3;
    }
}