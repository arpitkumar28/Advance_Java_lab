package EMP;

import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class EmployeeCRUD extends JFrame implements ActionListener {

    JLabel title, l1, l2, l3;
    JTextField t1, t2, t3;
    JButton save, search, update, delete, load;
    JTable table;
    DefaultTableModel model;

    Connection con;

    public EmployeeCRUD() {

        EMPCURD db = new EMPCURD();
        con = db.getConnection();

        setTitle("Employee Registration Desk");
        setSize(900, 500);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        title = new JLabel("Employee Registration By Arpit Kumar (24EARIT011)", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 22));
        title.setBounds(0, 20, getWidth(), 40);
        add(title);

        l1 = new JLabel("Employee ID");
        l1.setBounds(50, 80, 120, 25);
        add(l1);

        t1 = new JTextField();
        t1.setBounds(170, 80, 150, 25);
        add(t1);

        l2 = new JLabel("Employee Name");
        l2.setBounds(50, 120, 120, 25);
        add(l2);

        t2 = new JTextField();
        t2.setBounds(170, 120, 150, 25);
        add(t2);

        l3 = new JLabel("Mobile No.");
        l3.setBounds(50, 160, 120, 25);
        add(l3);

        t3 = new JTextField();
        t3.setBounds(170, 160, 150, 25);
        add(t3);

        save = new JButton("Save");
        save.setBounds(50, 220, 100, 30);

        search = new JButton("Search");
        search.setBounds(170, 220, 100, 30);

        update = new JButton("Update");
        update.setBounds(50, 270, 100, 30);

        delete = new JButton("Delete");
        delete.setBounds(170, 270, 100, 30);

        load = new JButton("Load");
        load.setBounds(110, 320, 100, 30);

        add(save);
        add(search);
        add(update);
        add(delete);
        add(load);

        save.addActionListener(this);
        search.addActionListener(this);
        update.addActionListener(this);
        delete.addActionListener(this);
        load.addActionListener(this);

        model = new DefaultTableModel();
        model.addColumn("Emp ID");
        model.addColumn("Employee Name");
        model.addColumn("Mobile No.");

        table = new JTable(model);

        JScrollPane sp = new JScrollPane(table);
        sp.setBounds(380, 70, 470, 300);
        add(sp);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        try {

            if (e.getSource() == save) {

                PreparedStatement ps = con.prepareStatement(
                        "INSERT INTO employee VALUES(?,?,?)");

                ps.setInt(1, Integer.parseInt(t1.getText()));
                ps.setString(2, t2.getText());
                ps.setString(3, t3.getText());

                ps.executeUpdate();

                JOptionPane.showMessageDialog(this, "Record Saved");

                t1.setText("");
                t2.setText("");
                t3.setText("");
            }

            else if (e.getSource() == search) {

                PreparedStatement ps = con.prepareStatement(
                        "SELECT * FROM employee WHERE empid=?");

                ps.setInt(1, Integer.parseInt(t1.getText()));

                ResultSet rs = ps.executeQuery();

                if (rs.next()) {
                    t2.setText(rs.getString("empname"));
                    t3.setText(rs.getString("empno"));
                } else {
                    JOptionPane.showMessageDialog(this, "Record Not Found");
                }
            }

            else if (e.getSource() == update) {

                PreparedStatement ps = con.prepareStatement(
                        "UPDATE employee SET empname=?, empno=? WHERE empid=?");

                ps.setString(1, t2.getText());
                ps.setString(2, t3.getText());
                ps.setInt(3, Integer.parseInt(t1.getText()));

                ps.executeUpdate();

                JOptionPane.showMessageDialog(this, "Record Updated");
            }

            else if (e.getSource() == delete) {

                PreparedStatement ps = con.prepareStatement(
                        "DELETE FROM employee WHERE empid=?");

                ps.setInt(1, Integer.parseInt(t1.getText()));

                ps.executeUpdate();

                JOptionPane.showMessageDialog(this, "Record Deleted");

                t1.setText("");
                t2.setText("");
                t3.setText("");
            }

            else if (e.getSource() == load) {

                model.setRowCount(0);

                Statement st = con.createStatement();
                ResultSet rs = st.executeQuery("SELECT * FROM employee");

                while (rs.next()) {

                    model.addRow(new Object[]{
                            rs.getInt("empid"),
                            rs.getString("empname"),
                            rs.getString("empno")
                    });
                }
            }

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    public static void main(String[] args) {
        new EmployeeCRUD();
    }
}