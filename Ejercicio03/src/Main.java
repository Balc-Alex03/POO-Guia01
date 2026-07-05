import javax.swing.JOptionPane;

public class Main
{
    //constante
    public static final double densidadGasolina = 0.750;

    public static void main(String[] args)
    {
        //declaracion y almacenamiento
        double r = solicitarRadio();
        double h = solicitarAltura();

        //calculo
        double volL = calcularVolumenLitros(r, h);
        double masGas = calcularMasaGasolina(volL);

        //salida
        imprimir(r, h, volL, masGas);
    }

    //datos
    public static double solicitarRadio()
    {
        String radio = JOptionPane.showInputDialog("Digite el radio del tanque (metros)");
        return Double.parseDouble(radio);
    }

    public static double solicitarAltura()
    {
        String altura = JOptionPane.showInputDialog("Digite la altura del tanque (metros)");
        return Double.parseDouble(altura);
    }

    //calculo
    public static double calcularVolumenLitros(double r, double h)
    {
        double volMetrosCubicos = Math.PI * (Math.pow(r, 2) * h);
        return volMetrosCubicos * 1000;
    }

    public static double calcularMasaGasolina(double volL)
    {
        double volMl = volL * 1000;
        double masaG = volMl * densidadGasolina;
        return masaG / 1000;
    }

    //salida
    public static void imprimir(double r, double h, double volL, double masGas)
    {
        System.out.printf("\t Radio del tanque: %.2f m", r);
        System.out.printf("\n\t Altura del tanque: %.2f m", h);
        System.out.printf("\n\t Volumen maximo de Diesel (tanque 1): %.2f L", volL);
        System.out.printf("\n\t Cantidad limite de Gasolina (tanque 2): %.2f kg", masGas);
    }
}