import javax.swing.JOptionPane;
public class TengoMiedo {
    public static void main(String[] args) {
        int suma = 0;
        for (int i = 1; i <= 5; i++) {
            String input = JOptionPane.showInputDialog(null, "Ingrese un numero:");
            double numero = Double.parseDouble(input);
            suma += numero;

        }
        double promedio = suma / 5;
        JOptionPane.showMessageDialog(null, "El resultado es de: " + promedio);
    }
}
