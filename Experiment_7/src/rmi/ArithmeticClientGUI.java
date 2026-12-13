package rmi;

import java.awt.*;
import java.rmi.registry.*;
import javax.swing.*;

public class ArithmeticClientGUI extends JFrame {

    JTextField n1, n2, result;
    Calculator calc;

    ArithmeticClientGUI() {

        try {
            Registry registry =
                LocateRegistry.getRegistry("localhost", 1099);
            calc = (Calculator) registry.lookup("CalculatorService");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                "Start Server.java first!");
            return;
        }

        setTitle("Arithmetic Operation Using RMI");
        setSize(600, 430);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        JPanel main = new JPanel(new BorderLayout(8, 8));
        main.setBackground(new Color(220, 230, 250));
        main.setBorder(
            BorderFactory.createEmptyBorder(8, 8, 8, 8)
        );

        JPanel header = new JPanel();
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));
        header.setBackground(new Color(25, 35, 75));

        JLabel title =
            new JLabel("Arithmetic Operation Using RMI");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel student =
            new JLabel("By Arpit Kumar | 24EARIT011");
        student.setForeground(Color.WHITE);
        student.setFont(new Font("Arial", Font.BOLD, 12));
        student.setAlignmentX(Component.CENTER_ALIGNMENT);

        header.add(Box.createVerticalStrut(7));
        header.add(title);
        header.add(Box.createVerticalStrut(4));
        header.add(student);
        header.add(Box.createVerticalStrut(7));

        JPanel input =
            new JPanel(new GridLayout(3, 2, 15, 8));

        input.setBackground(new Color(245, 248, 255));
        input.setBorder(
            BorderFactory.createEmptyBorder(15, 30, 15, 30)
        );

        JLabel l1 =
            new JLabel("Enter First Number:");

        JLabel l2 =
            new JLabel("Enter Second Number:");

        JLabel l3 =
            new JLabel("Result:");

        l1.setFont(new Font("Arial", Font.BOLD, 15));
        l2.setFont(new Font("Arial", Font.BOLD, 15));
        l3.setFont(new Font("Arial", Font.BOLD, 15));

        l1.setForeground(new Color(30, 40, 70));
        l2.setForeground(new Color(30, 40, 70));
        l3.setForeground(new Color(30, 40, 70));

        n1 = new JTextField();
        n2 = new JTextField();
        result = new JTextField();

        n1.setFont(new Font("Arial", Font.PLAIN, 15));
        n2.setFont(new Font("Arial", Font.PLAIN, 15));
        result.setFont(new Font("Arial", Font.BOLD, 15));

        n1.setPreferredSize(new Dimension(250, 32));
        n2.setPreferredSize(new Dimension(250, 32));
        result.setPreferredSize(new Dimension(250, 32));

        result.setEditable(false);
        result.setBackground(new Color(220, 230, 250));

        input.add(l1);
        input.add(n1);
        input.add(l2);
        input.add(n2);
        input.add(l3);
        input.add(result);

        JPanel buttons =
            new JPanel(new GridLayout(1, 4, 10, 10));

        buttons.setBackground(new Color(220, 230, 250));

        buttons.setBorder(
            BorderFactory.createEmptyBorder(8, 20, 12, 20)
        );

        JButton addButton =
            makeButton("ADD", new Color(45, 100, 190));

        JButton subtractButton =
            makeButton("SUBTRACT", new Color(105, 70, 180));

        JButton multiplyButton =
            makeButton("MULTIPLY", new Color(30, 145, 110));

        JButton divideButton =
            makeButton("DIVIDE", new Color(220, 125, 45));

        buttons.add(addButton);
        buttons.add(subtractButton);
        buttons.add(multiplyButton);
        buttons.add(divideButton);

        addButton.addActionListener(e -> calculate("add"));
        subtractButton.addActionListener(e -> calculate("sub"));
        multiplyButton.addActionListener(e -> calculate("mul"));
        divideButton.addActionListener(e -> calculate("div"));

        main.add(header, BorderLayout.NORTH);
        main.add(input, BorderLayout.CENTER);
        main.add(buttons, BorderLayout.SOUTH);

        add(main);
    }

    JButton makeButton(String text, Color color) {

        JButton b = new JButton(text);

        b.setFont(new Font("Arial", Font.BOLD, 12));
        b.setForeground(Color.WHITE);
        b.setBackground(color);
        b.setOpaque(true);
        b.setContentAreaFilled(true);
        b.setBorderPainted(false);
        b.setFocusPainted(false);
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));

        return b;
    }

    void calculate(String operation) {

        try {

            int a = Integer.parseInt(n1.getText());
            int b = Integer.parseInt(n2.getText());

            double answer;

            if (operation.equals("add"))
                answer = calc.add(a, b);

            else if (operation.equals("sub"))
                answer = calc.subtract(a, b);

            else if (operation.equals("mul"))
                answer = calc.multiply(a, b);

            else {

                if (b == 0) {
                    JOptionPane.showMessageDialog(
                        this,
                        "Cannot divide by zero!"
                    );
                    return;
                }

                answer = calc.divide(a, b);
            }

            result.setText(
                answer == (int) answer
                ? String.valueOf((int) answer)
                : String.valueOf(answer)
            );

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                this,
                "Enter valid numbers!"
            );

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                this,
                "RMI Error: " + e.getMessage()
            );
        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(
            () -> new ArithmeticClientGUI().setVisible(true)
        );
    }
}