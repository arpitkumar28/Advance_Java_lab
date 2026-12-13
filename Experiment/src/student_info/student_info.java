package student_info;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class student_info extends JFrame implements ActionListener {

    JLabel title, banner;
    JLabel lblName, lblRoll, lblCourse, lblBranch;
    JTextField txtName, txtRoll, txtCourse, txtBranch;
    JButton btnSubmit;

    public student_info() {

        title = new JLabel("STUDENT INFORMATION FORM", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        title.setBounds(20, 10, 360, 30);

        banner = new JLabel("Developed By: Arpit Kumar (24EARIT011)", SwingConstants.CENTER);
        banner.setFont(new Font("Arial", Font.ITALIC, 14));
        banner.setBounds(20, 45, 360, 25);

        lblName = new JLabel("Student Name:");
        lblRoll = new JLabel("Roll Number:");
        lblCourse = new JLabel("Course:");
        lblBranch = new JLabel("Branch:");

        txtName = new JTextField();
        txtRoll = new JTextField();
        txtCourse = new JTextField();
        txtBranch = new JTextField();

        btnSubmit = new JButton("Submit");

        lblName.setBounds(40, 90, 120, 25);
        txtName.setBounds(170, 90, 180, 25);

        lblRoll.setBounds(40, 130, 120, 25);
        txtRoll.setBounds(170, 130, 180, 25);

        lblCourse.setBounds(40, 170, 120, 25);
        txtCourse.setBounds(170, 170, 180, 25);

        lblBranch.setBounds(40, 210, 120, 25);
        txtBranch.setBounds(170, 210, 180, 25);

        btnSubmit.setBounds(150, 255, 100, 30);
        btnSubmit.addActionListener(this);

        add(title);
        add(banner);

        add(lblName);
        add(txtName);

        add(lblRoll);
        add(txtRoll);

        add(lblCourse);
        add(txtCourse);

        add(lblBranch);
        add(txtBranch);

        add(btnSubmit);

        setTitle("Student Information Form");
        setSize(420, 350);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        String message = "Student Name : " + txtName.getText()
                + "\nRoll Number : " + txtRoll.getText()
                + "\nCourse : " + txtCourse.getText()
                + "\nBranch : " + txtBranch.getText();

        JOptionPane.showMessageDialog(this, message, "Student Details", JOptionPane.INFORMATION_MESSAGE);
    }

    public static void main(String[] args) {
        new student_info();
    }
}