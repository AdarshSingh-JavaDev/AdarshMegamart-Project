package AdarshMegaMart;

import java.sql.*;
import java.awt.Color;
import java.awt.Font;

import javax.swing.*;

public class Login {

    Login() {
        main(null);
    }

    public static void main(String[] args) {

        JFrame f = new JFrame();
        f.setBounds(420, 120, 500, 550);
        f.getContentPane().setBackground(new Color(64, 75, 85));

        JLabel h = new JLabel("Login Now");
        h.setBounds(148, 20, 250, 50);
        Font font = new Font("SansSerif", Font.BOLD, 40);
        h.setFont(font);
        h.setForeground(new Color(243, 244, 246));
        f.add(h);

        JLabel username = new JLabel("Email ID:");
        username.setBounds(70, 150, 120, 50);
        Font font2 = new Font("Arial", Font.BOLD, 16);
        username.setForeground(new Color(243, 244, 246));
        username.setFont(font2);
        f.add(username);
        JTextField usernametxt = new JTextField();
        usernametxt.setBounds(175, 150, 200, 41);
        usernametxt.setForeground(new Color(60, 60, 60));
        f.add(usernametxt);

        JLabel password = new JLabel("Password:");
        password.setBounds(70, 230, 90, 50);
        password.setForeground(new Color(243, 244, 246));
        Font font3 = new Font("Arial", Font.BOLD, 16);
        password.setFont(font3);
        f.add(password);
        JPasswordField passwordtxt = new JPasswordField();
        passwordtxt.setBounds(175, 230, 200, 41);
        passwordtxt.setForeground(new Color(60, 60, 60));
        f.add(passwordtxt);

        JButton bt = new JButton("Login");
        bt.setBounds(160, 320, 90, 35);
        Font font4 = new Font("Arial", Font.BOLD, 17);
        bt.setFont(font4);
        bt.setForeground(new Color(50, 50, 50));
        bt.setBackground(new Color(200, 180, 100));
        f.add(bt);
        JButton back = new JButton("Back");
        back.setBounds(240, 320, 90, 35);
        back.setFont(font4);
        back.setForeground(new Color(50, 50, 50));
        back.setBackground(new Color(200, 180, 100));
        f.add(back);
        back.addActionListener(e -> {
            f.dispose();
            new AdarshMegamart();
        });
        JLabel r = new JLabel("New User ? Create Account-- ");
        r.setBounds(80, 400, 300, 50);
        r.setForeground(new Color(140, 140, 140));
        r.setFont(font4);
        f.add(r);
        JButton rbtn = new JButton("Register");
        rbtn.setBounds(330, 410, 100, 30);
        rbtn.setFont(font4);
        rbtn.setBackground(new Color(220, 220, 220));
        rbtn.setForeground(new Color(85, 107, 47));
        f.add(rbtn);

        JLabel cngpassword = new JLabel("Want To Change Password? ");
        cngpassword.setBounds(80, 450, 300, 50);
        cngpassword.setForeground(new Color(140, 140, 140));
        cngpassword.setFont(font4);
        f.add(cngpassword);
        JButton cngpasswordbtn = new JButton("Change");
        cngpasswordbtn.setBounds(330, 460, 100, 30);
        cngpasswordbtn.setFont(font4);
        cngpasswordbtn.setBackground(new Color(220, 220, 220));
        cngpasswordbtn.setForeground(new Color(85, 107, 47));

        // event=>
        cngpasswordbtn.addActionListener(e -> {
            f.dispose();
            new PasswordChanger();
        });
        rbtn.addActionListener(e -> {
            f.dispose();
            new Registration();
        });
        bt.addActionListener(e -> {
            try {
                if (usernametxt.getText().equals("")) {
                    JOptionPane.showMessageDialog(usernametxt, "Username Requied");
                } else if (passwordtxt.getText().equals("")) {
                    JOptionPane.showMessageDialog(passwordtxt, "Password Required");
                } else {
                    String query = "SELECT Name FROM Users AS r WHERE r.email='" + usernametxt.getText() + "'AND r.password='" + passwordtxt.getText() + "'";
                    PreparedStatement pstemp = Registration.cn().prepareStatement(query);
                    ResultSet rstemp = pstemp.executeQuery();
                    if (rstemp.next()) {
                        JOptionPane.showMessageDialog(bt, "Succesfull Loged in ...");
                        new AdarshMegamart(usernametxt.getText());
                        pstemp.close();
                        f.dispose();
                    }
                    else{
                        JOptionPane.showMessageDialog(bt, "Email Or Password Invalid");
                    }

                }

            } catch (Exception er) {
                System.out.println(er);
            }
        });
        f.add(cngpasswordbtn);
        f.setResizable(false);
        f.setLayout(null);
        f.setVisible(true);
        f.setTitle("Login Window");
    }
}
