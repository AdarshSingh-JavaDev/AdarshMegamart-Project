package AdarshMegaMart;

import java.awt.Color;
import java.awt.Font;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

public class Registration {

    Registration() {
        main(null);
    }
    public static void main(String[] x) {
        JFrame f = new JFrame();
        f.setBounds(400, 100, 500, 500);
        f.getContentPane().setBackground(new Color(64, 75, 85));
        JLabel head = new JLabel("Registration");
        head.setForeground(txtcolor());
        head.setBounds(170, 10, 300, 60);
        head.setFont(new Font("", Font.BOLD, 25));
        f.add(head);

        JLabel name = new JLabel("Name:");
        name.setForeground(txtcolor());
        name.setBounds(50, 100, 100, 50);
        f.add(name);
        JTextField nametxt = new JTextField();
        nametxt.setBounds(50, 135, 150, 31);
        f.add(nametxt);
        JLabel mono = new JLabel("Mobile No:");
        mono.setForeground(txtcolor());
        mono.setBounds(250, 100, 100, 50);
        f.add(mono);
        JTextField monotxt = new JTextField();
        monotxt.setBounds(250, 135, 150, 31);
        f.add(monotxt);
        JLabel dob = new JLabel("DOB:");
        dob.setBounds(50, 170, 100, 50);
        dob.setForeground(txtcolor());
        f.add(dob);
        JTextField dobtxt = new JTextField();
        dobtxt.setBounds(50, 205, 150, 31);
        f.add(dobtxt);
        JLabel gender = new JLabel("Gender:");
        gender.setForeground(txtcolor());
        gender.setBounds(250, 170, 100, 50);
        f.add(gender);
        JTextField gendertxt = new JTextField();
        gendertxt.setBounds(250, 205, 150, 31);
        f.add(gendertxt);
        JLabel email = new JLabel("Email:");
        email.setForeground(txtcolor());
        email.setBounds(50, 240, 100, 50);
        f.add(email);
        JTextField emailtxt = new JTextField();
        emailtxt.setBounds(50, 275, 150, 31);
        f.add(emailtxt);
        JLabel aadhaar = new JLabel("Aadhaar No:");
        aadhaar.setForeground(txtcolor());
        aadhaar.setBounds(250, 240, 150, 50);
        f.add(aadhaar);
        JTextField aadhaartxt = new JTextField();
        aadhaartxt.setBounds(250, 275, 150, 31);
        f.add(aadhaartxt);
        JLabel password = new JLabel("Password:");
        password.setForeground(txtcolor());
        password.setBounds(50, 310, 100, 50);
        f.add(password);
        JPasswordField passwordtxt = new JPasswordField();
        passwordtxt.setBounds(50, 345, 150, 31);
        f.add(passwordtxt);
        JLabel cnfpassword = new JLabel("Confirm Password:");
        cnfpassword.setForeground(txtcolor());
        cnfpassword.setBounds(250, 310, 150, 50);
        f.add(cnfpassword);
        JPasswordField cnfpasswordtxt = new JPasswordField();
        cnfpasswordtxt.setBounds(250, 345, 150, 31);
        f.add(cnfpasswordtxt);
        JButton btn = new JButton("Register");
        btn.setBounds(125, 410, 100, 30);
        btn.setBackground(new Color(0, 199, 190));
        f.add(btn);
        JButton back = new JButton("Back");
        back.setBounds(215, 410, 100, 30);
        back.setBackground(new Color(0, 199, 190));

        f.add(back);
        back.addActionListener(e -> {
            new Login();
            f.dispose();
        });
        btn.addActionListener(e -> {
            if (nametxt.getText().equals("")) {
                JOptionPane.showMessageDialog(nametxt, "Name is required");
            } else if (monotxt.getText().equals("")) {
                JOptionPane.showMessageDialog(monotxt, "MObile No. is required");
            } else if (dobtxt.getText().equals("")) {
                JOptionPane.showMessageDialog(dobtxt, "DOB is required");
            } else if (gendertxt.getText().equals("")) {
                JOptionPane.showMessageDialog(gendertxt, "Gender is required");
            } else if (emailtxt.getText().equals("")) {
                JOptionPane.showMessageDialog(emailtxt, "Email is required");
            } else if (aadhaartxt.getText().equals("")) {
                JOptionPane.showMessageDialog(aadhaartxt, "Aadhaar No. is required");
            } else if (passwordtxt.getText().equals("")) {
                JOptionPane.showMessageDialog(passwordtxt, "Password is required");
            } else if (cnfpasswordtxt.getText().equals("")) {
                JOptionPane.showMessageDialog(cnfpasswordtxt, "Confirm password is required");
            } else {
                if (passwordtxt.getText().equals(cnfpasswordtxt.getText())) {
                    try {
                        Connection cntemp = cn();
                        String query = "INSERT INTO Users(Name, Mobile_no, DOB, Gender, Email, Aadhaar_no, Password) VALUES ('"
                                + nametxt.getText() + "',"
                                + monotxt.getText() + ",'"
                                + dobtxt.getText() + "','"
                                + gendertxt.getText() + "','"
                                + emailtxt.getText() + "',"
                                + aadhaartxt.getText() + ",'"
                                + passwordtxt.getText() + "')";
                        PreparedStatement pstemp = cntemp.prepareStatement(query);
                        int i = pstemp.executeUpdate();
                        pstemp.close();
                        if (i > 0) {
                            nametxt.setText("");
                            monotxt.setText("");
                            dobtxt.setText("");
                            gendertxt.setText("");
                            emailtxt.setText("");
                            aadhaartxt.setText("");
                            passwordtxt.setText("");
                            JOptionPane.showMessageDialog(btn, "Succesfull... Login to Continue");
                            new Login();
                            f.dispose();
                        } else {
                            JOptionPane.showConfirmDialog(btn, "Failed");
                        }

                    } catch (Exception er) {
                        System.out.println(er.getMessage());
                    }

                } else {
                    JOptionPane.showMessageDialog(cnfpasswordtxt, "Confirm password Does not match with password");
                }
            }
        });

        f.setLayout(null);
        f.setResizable(false);
        f.setTitle("New Registration");
        f.setVisible(true);
    }
     public static Connection cn() {
        Connection connect = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            connect = DriverManager.getConnection("jdbc:mysql://localhost:3306/AdarshMegaMart", "root", "Singh@123");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return connect;
    }

    public static Color txtcolor() {

        return new Color(243, 244, 246);
    }
}
