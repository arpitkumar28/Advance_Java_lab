package student_info;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class selection_inputs extends JFrame implements ActionListener {

    JLabel title, banner;
    JLabel lblLanguage, lblGender, lblCourse;

    JCheckBox cbJava, cbPython, cbCpp;

    JRadioButton rbMale, rbFemale, rbOther;

    JComboBox<String> comboCourse;

    JButton btnSubmit;

    ButtonGroup bg;

    public selection_inputs() {

        setTitle("Selection Input Form");
        setSize(700,420);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        getContentPane().setBackground(new Color(33,150,243));

        title = new JLabel("SELECTION INPUT FORM",SwingConstants.CENTER);
        title.setBounds(0,15,700,35);
        title.setFont(new Font("Arial",Font.BOLD,28));
        title.setForeground(Color.WHITE);

        banner = new JLabel("Developed By : Arpit Kumar (24EARIT011)",SwingConstants.CENTER);
        banner.setBounds(0,50,700,25);
        banner.setFont(new Font("Arial",Font.BOLD,18));
        banner.setForeground(Color.YELLOW);

        lblLanguage = new JLabel("Programming Languages");
        lblLanguage.setBounds(40,100,220,30);
        lblLanguage.setFont(new Font("Arial",Font.BOLD,18));
        lblLanguage.setForeground(Color.WHITE);

        cbJava = new JCheckBox("Java");
        cbPython = new JCheckBox("Python");
        cbCpp = new JCheckBox("C++");

        cbJava.setBounds(280,100,80,30);
        cbPython.setBounds(380,100,90,30);
        cbCpp.setBounds(500,100,80,30);

        cbJava.setOpaque(false);
        cbPython.setOpaque(false);
        cbCpp.setOpaque(false);

        cbJava.setForeground(Color.WHITE);
        cbPython.setForeground(Color.WHITE);
        cbCpp.setForeground(Color.WHITE);

        cbJava.setFont(new Font("Arial",Font.BOLD,16));
        cbPython.setFont(new Font("Arial",Font.BOLD,16));
        cbCpp.setFont(new Font("Arial",Font.BOLD,16));

        lblGender = new JLabel("Gender");
        lblGender.setBounds(40,170,150,30);
        lblGender.setFont(new Font("Arial",Font.BOLD,18));
        lblGender.setForeground(Color.WHITE);

        rbMale = new JRadioButton("Male");
        rbFemale = new JRadioButton("Female");
        rbOther = new JRadioButton("Other");

        rbMale.setBounds(280,170,90,30);
        rbFemale.setBounds(390,170,100,30);
        rbOther.setBounds(510,170,90,30);

        rbMale.setOpaque(false);
        rbFemale.setOpaque(false);
        rbOther.setOpaque(false);

        rbMale.setForeground(Color.WHITE);
        rbFemale.setForeground(Color.WHITE);
        rbOther.setForeground(Color.WHITE);

        rbMale.setFont(new Font("Arial",Font.BOLD,16));
        rbFemale.setFont(new Font("Arial",Font.BOLD,16));
        rbOther.setFont(new Font("Arial",Font.BOLD,16));

        bg = new ButtonGroup();
        bg.add(rbMale);
        bg.add(rbFemale);
        bg.add(rbOther);

        lblCourse = new JLabel("Course");
        lblCourse.setBounds(40,240,150,30);
        lblCourse.setFont(new Font("Arial",Font.BOLD,18));
        lblCourse.setForeground(Color.WHITE);

        String course[]={
                "B.Tech",
                "BCA",
                "B.Sc",
                "MCA",
                "M.Tech"
        };

        comboCourse = new JComboBox<>(course);
        comboCourse.setBounds(280,240,300,35);
        comboCourse.setFont(new Font("Arial",Font.PLAIN,16));

        btnSubmit = new JButton("SUBMIT");
        btnSubmit.setBounds(250,320,180,45);
        btnSubmit.setFont(new Font("Arial", Font.BOLD, 18));
        btnSubmit.setBackground(new Color(46, 204, 113));
        btnSubmit.setForeground(Color.BLACK);     // Black text is visible on macOS
        btnSubmit.setFocusPainted(false);
        btnSubmit.setOpaque(true);
        btnSubmit.setBorderPainted(true);

        btnSubmit.addActionListener(this);

        add(title);
        add(banner);

        add(lblLanguage);
        add(cbJava);
        add(cbPython);
        add(cbCpp);

        add(lblGender);
        add(rbMale);
        add(rbFemale);
        add(rbOther);

        add(lblCourse);
        add(comboCourse);

        add(btnSubmit);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        String language = "";

        if (cbJava.isSelected())
            language += "Java ";

        if (cbPython.isSelected())
            language += "Python ";

        if (cbCpp.isSelected())
            language += "C++ ";

        if (language.equals(""))
            language = "None";

        String gender = "";

        if (rbMale.isSelected())
            gender = "Male";
        else if (rbFemale.isSelected())
            gender = "Female";
        else if (rbOther.isSelected())
            gender = "Other";
        else
            gender = "Not Selected";

        String course = comboCourse.getSelectedItem().toString();

        JOptionPane.showMessageDialog(
                this,
                "========== SELECTION DETAILS ==========\n\n"
                + "Programming Languages : " + language
                + "\nGender : " + gender
                + "\nCourse : " + course
                + "\n\nDeveloped By:\nArpit Kumar (24EARIT011)",
                "Selection Details",
                JOptionPane.INFORMATION_MESSAGE);
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new selection_inputs();
            }
        });

    }
}