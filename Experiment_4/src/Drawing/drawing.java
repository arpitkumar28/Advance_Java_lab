package Drawing;

import javax.swing.*;
import java.awt.*;

public class drawing extends JPanel {

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        g.setFont(new Font("Arial", Font.PLAIN, 28));
        g.drawString("Hello World", 100, 80);

        g.drawRect(100, 120, 250, 150);

        g.fillOval(140, 320, 180, 100);
    }

    public static void main(String[] args) {

        JFrame frame = new JFrame("Drawing by Arpit Kumar");

        frame.add(new drawing());

        frame.setSize(500, 500);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}