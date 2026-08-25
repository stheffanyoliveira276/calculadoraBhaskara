import javax.swing.*;
import java.awt.*;

public class bhaskara {

    public static void main(String[] args) {

        JFrame janela = new JFrame("Calculadora de Bhaskara");
        janela.setSize(400, 400);
        janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        janela.setLayout(new GridLayout(7, 2, 10, 10));

        JLabel labelA = new JLabel("Digite o valor de A:");
        JTextField campoA = new JTextField();

        JLabel labelB = new JLabel("Digite o valor de B:");
        JTextField campoB = new JTextField();

        JLabel labelC = new JLabel("Digite o valor de C:");
        JTextField campoC = new JTextField();

        JButton botaoCalcular = new JButton("CALCULAR");

        JButton botaoLimpar = new JButton("LIMPAR");

        JLabel resultado = new JLabel("Resultado.");

        janela.add(labelA);
        janela.add(campoA);

        janela.add(labelB);
        janela.add(campoB);

        janela.add(labelC);
        janela.add(campoC);

        janela.add(botaoCalcular);
        janela.add(botaoLimpar);

        janela.add(new JLabel("Resultado:"));
        janela.add(resultado);

        botaoCalcular.addActionListener(e -> {

            double a = Double.parseDouble(campoA.getText());
            double b = Double.parseDouble(campoB.getText());
            double c = Double.parseDouble(campoC.getText());

            double delta = b * b - 4 * a * c;

            if (delta < 0) {

                resultado.setText("Não possui raízes reais.");

            } else if (delta == 0) {

                double x1 = -b / (2 * a);

                resultado.setText(
                    "Delta: " + delta + " | X1: " + x1
                );

            } else {

                double x1 = (-b + Math.sqrt(delta)) / (2 * a);
                double x2 = (-b - Math.sqrt(delta)) / (2 * a);

                resultado.setText(
                    "<html>Delta: " + delta +
                    "<br>X1 = " + x1 +
                    "<br>X2 = " + x2 + "</html>"
                );
            }
        });

        // Botão LIMPAR
        botaoLimpar.addActionListener(e -> {

            campoA.setText("");
            campoB.setText("");
            campoC.setText("");

            resultado.setText("Resultado.");
        });

        janela.setLocationRelativeTo(null);
        janela.setVisible(true);
    }
}

/*
Eu tive dificuldade em instalar o JDK no Windows e resolvi com a ajuda da IA
para me auxiliar na instalação e execução.
*/