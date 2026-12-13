package calculator;

import java.awt.event.*;
import javax.swing.*;

public class CalculatorController implements ActionListener {

    CalculatorModel model;
    CalculatorView view;

    double firstNumber = 0;
    String operator = "";

    public CalculatorController(CalculatorModel model, CalculatorView view) {

        this.model = model;
        this.view = view;

        JButton[] buttons = {
                view.b0, view.b1, view.b2, view.b3,
                view.b4, view.b5, view.b6, view.b7,
                view.b8, view.b9, view.bDot,
                view.bAdd, view.bSub, view.bMul,
                view.bDiv, view.bMod,
                view.bEqual, view.bAC, view.bDEL
        };

        for (JButton b : buttons) {
            b.addActionListener(this);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        String cmd = e.getActionCommand();

        // Numbers
        if ("0123456789.".contains(cmd)) {
            view.display.setText(view.display.getText() + cmd);
            return;
        }

        // AC
        if (cmd.equals("AC")) {
            firstNumber = 0;
            operator = "";
            view.display.setText("");
            return;
        }

        // DEL
        if (cmd.equals("DEL")) {
            String text = view.display.getText();

            if (!text.isEmpty()) {
                view.display.setText(text.substring(0, text.length() - 1));
            }
            return;
        }

        // Operators
        if (cmd.equals("+") || cmd.equals("-") ||
            cmd.equals("*") || cmd.equals("/") ||
            cmd.equals("%")) {

            if (!view.display.getText().isEmpty()) {
                firstNumber = Double.parseDouble(view.display.getText());
                operator = cmd;
                view.display.setText("");
            }
            return;
        }

        // Equals
        if (cmd.equals("=")) {

            if (view.display.getText().isEmpty())
                return;

            double secondNumber =
                    Double.parseDouble(view.display.getText());

            double result =
                    model.calculate(firstNumber, secondNumber, operator);

            if (result == (int) result)
                view.display.setText(String.valueOf((int) result));
            else
                view.display.setText(String.valueOf(result));

            firstNumber = result;
            operator = "";
        }
    }
}