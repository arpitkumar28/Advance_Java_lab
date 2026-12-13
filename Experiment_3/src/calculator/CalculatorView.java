package calculator;

import javax.swing.*;
import java.awt.*;

public class CalculatorView extends JFrame {

    JTextField display;

    JButton bAC, bDEL, bMod, bDiv;
    JButton b7, b8, b9, bMul;
    JButton b4, b5, b6, bSub;
    JButton b1, b2, b3, bAdd;
    JButton b0, bDot, bEqual;

    public CalculatorView() {

        setTitle("MVC Calculator");
        setSize(370,600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);

        getContentPane().setBackground(new Color(33,150,243));

        JLabel heading = new JLabel("JAVA CALCULATOR",SwingConstants.CENTER);
        heading.setBounds(20,10,310,35);
        heading.setFont(new Font("Arial",Font.BOLD,26));
        heading.setForeground(Color.WHITE);

        JLabel banner = new JLabel("By Arpit Kumar (24EARIT011)",SwingConstants.CENTER);
        banner.setBounds(20,45,310,25);
        banner.setFont(new Font("Arial",Font.BOLD,16));
        banner.setForeground(Color.YELLOW);

        display = new JTextField();
        display.setBounds(20,80,310,50);
        display.setFont(new Font("Arial",Font.BOLD,24));
        display.setHorizontalAlignment(JTextField.RIGHT);
        display.setEditable(false);
        display.setBackground(Color.BLACK);
        display.setForeground(Color.GREEN);
        display.setCaretColor(Color.GREEN);
        display.setBorder(BorderFactory.createLineBorder(Color.WHITE,2));

        add(heading);
        add(banner);
        add(display);

        bAC = new JButton("AC");
        bDEL = new JButton("DEL");
        bMod = new JButton("%");
        bDiv = new JButton("/");

        b7 = new JButton("7");
        b8 = new JButton("8");
        b9 = new JButton("9");
        bMul = new JButton("*");

        b4 = new JButton("4");
        b5 = new JButton("5");
        b6 = new JButton("6");
        bSub = new JButton("-");

        b1 = new JButton("1");
        b2 = new JButton("2");
        b3 = new JButton("3");
        bAdd = new JButton("+");

        b0 = new JButton("0");
        bDot = new JButton(".");
        bEqual = new JButton("=");
        // Button Positions

        bAC.setBounds(20,150,70,60);
        bDEL.setBounds(100,150,70,60);
        bMod.setBounds(180,150,70,60);
        bDiv.setBounds(260,150,70,60);

        b7.setBounds(20,220,70,60);
        b8.setBounds(100,220,70,60);
        b9.setBounds(180,220,70,60);
        bMul.setBounds(260,220,70,60);

        b4.setBounds(20,290,70,60);
        b5.setBounds(100,290,70,60);
        b6.setBounds(180,290,70,60);
        bSub.setBounds(260,290,70,60);

        b1.setBounds(20,360,70,60);
        b2.setBounds(100,360,70,60);
        b3.setBounds(180,360,70,60);
        bAdd.setBounds(260,360,70,60);

        b0.setBounds(20,430,70,60);
        bDot.setBounds(100,430,70,60);
        bEqual.setBounds(180,430,150,60);

        // Number Buttons

        JButton[] numbers = {
                b0,b1,b2,b3,b4,
                b5,b6,b7,b8,b9
        };

        for(JButton b : numbers){

            b.setBackground(Color.WHITE);
            b.setForeground(Color.BLACK);
            b.setFont(new Font("Arial",Font.BOLD,20));
            b.setFocusPainted(false);
        }

        // Operator Buttons

        JButton[] operators = {
                bAdd,bSub,bMul,bDiv
        };

        for(JButton b : operators){

            b.setBackground(new Color(255,152,0));
            b.setForeground(Color.WHITE);
            b.setFont(new Font("Arial",Font.BOLD,22));
            b.setFocusPainted(false);
        }

        // AC & DEL

        bAC.setBackground(new Color(244,67,54));
        bDEL.setBackground(new Color(244,67,54));

        bAC.setForeground(Color.WHITE);
        bDEL.setForeground(Color.WHITE);

        bAC.setFont(new Font("Arial",Font.BOLD,18));
        bDEL.setFont(new Font("Arial",Font.BOLD,18));

        // %

        bMod.setBackground(new Color(156,39,176));
        bMod.setForeground(Color.WHITE);
        bMod.setFont(new Font("Arial",Font.BOLD,20));

        // Equal

        bEqual.setBackground(new Color(76,175,80));
        bEqual.setForeground(Color.WHITE);
        bEqual.setFont(new Font("Arial",Font.BOLD,24));
        // Add all buttons

        add(bAC);
        add(bDEL);
        add(bMod);
        add(bDiv);

        add(b7);
        add(b8);
        add(b9);
        add(bMul);

        add(b4);
        add(b5);
        add(b6);
        add(bSub);

        add(b1);
        add(b2);
        add(b3);
        add(bAdd);

        add(b0);
        add(bDot);
        add(bEqual);

        setVisible(true);
    }
    
    private void styleButton(JButton button, Color bg, Color fg) {
        button.setFont(new Font("Arial", Font.BOLD, 20));
        button.setBackground(bg);
        button.setForeground(fg);
        button.setFocusPainted(false);
        button.setOpaque(true);
        button.setBorderPainted(false);
    }
}