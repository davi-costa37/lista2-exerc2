package lista2rec;

import javax.swing.JOptionPane;

public class exerc2 {

    public static void main(String[] args) {

        int dividendo = Integer.parseInt(
                JOptionPane.showInputDialog("Digite o dividendo:")
        );

        int divisor = Integer.parseInt(
                JOptionPane.showInputDialog("Digite o divisor:")
        );

        recursivacontrollerex2 controller = new recursivacontrollerex2();

        int resto = controller.calcularResto(dividendo, divisor);

        JOptionPane.showMessageDialog(null,
                "Resto da divisão: " + resto);
    }
}