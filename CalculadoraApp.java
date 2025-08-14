import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CalculadoraApp extends JFrame {
    private JTextField campo1, campo2;
    private JLabel resultado;
    private Calculadora calculadora;

    public CalculadoraApp() {
        calculadora = new Calculadora();

        setTitle("Calculadora Simples");
        setSize(300, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(5, 2));

        add(new JLabel("Número 1:"));
        campo1 = new JTextField();
        add(campo1);

        add(new JLabel("Número 2:"));
        campo2 = new JTextField();
        add(campo2);

        JButton btnSomar = new JButton("Somar");
        JButton btnSubtrair = new JButton("Subtrair");
        JButton btnMultiplicar = new JButton("Multiplicar");
        JButton btnDividir = new JButton("Dividir");

        btnSomar.addActionListener(e -> calcular("soma"));
        btnSubtrair.addActionListener(e -> calcular("subtracao"));
        btnMultiplicar.addActionListener(e -> calcular("multiplicacao"));
        btnDividir.addActionListener(e -> calcular("divisao"));

        add(btnSomar);
        add(btnSubtrair);
        add(btnMultiplicar);
        add(btnDividir);

        resultado = new JLabel("Resultado: ");
        add(resultado);

        setVisible(true);
    }

    private void calcular(String operacao) {
        try {
            double num1 = Double.parseDouble(campo1.getText());
            double num2 = Double.parseDouble(campo2.getText());
            double res = 0;

            switch (operacao) {
                case "soma":
                    res = calculadora.somar(num1, num2);
                    break;
                case "subtracao":
                    res = calculadora.subtrair(num1, num2);
                    break;
                case "multiplicacao":
                    res = calculadora.multiplicar(num1, num2);
                    break;
                case "divisao":
                    res = calculadora.dividir(num1, num2);
                    break;
            }

            resultado.setText("Resultado: " + res);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Digite valores válidos.");
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    public static void main(String[] args) {
        new CalculadoraApp();
    }
}
