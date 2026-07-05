import javax.swing.JOptionPane;

public class Main
{
    public static void main(String[] args)
    {
        //declaracion
        String primernumero;
        String segundonumero;
        int numero1, numero2;
        int suma;

        //primera y segunda cadena de texto brindada por usuario + traduccion a numero entero
        primernumero = JOptionPane.showInputDialog("Digite el primer numero");
        segundonumero = JOptionPane.showInputDialog("Digite el segundo numero");
        numero1 = Integer.parseInt(primernumero);
        numero2 = Integer.parseInt(segundonumero);

        //filtro (validacion)
        if (numero1 < 0 || numero2 < 0)
        {
            JOptionPane.showMessageDialog(null, "No se puede operar con numeros negativos","Error!", JOptionPane.ERROR_MESSAGE);
            System.exit(0);
        }

        //suma y salida
        suma = numero1 + numero2;
        JOptionPane.showMessageDialog(null, String.format("La suma de %s y %s da como resultado: %d", primernumero, segundonumero, suma),
                                 "Resultado",JOptionPane.PLAIN_MESSAGE);
        System.exit(0);
    }
}