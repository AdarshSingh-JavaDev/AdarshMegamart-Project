package AdarshMegaMart;

import java.awt.Color;
import java.awt.Font;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.*;

public class PasswordChanger {

    static Font fontit() {
        Font f = new Font("Times New Roman", Font.PLAIN, 15);
        return f;
    }

    static Font fontbtn() {
        Font f = new Font("Times New Roman", Font.BOLD, 14);
        return f;
    }

    static Font c() {
        Font c = new Font("Times New Roman", Font.TRUETYPE_FONT, 26);
        return c;
    }

    static Color flt() {
        Color f = new Color(243, 244, 246);
        return f;
    }

    static Color ft() {
        Color f = Color.BLACK;
        return f;
    }

    PasswordChanger() {
        main(null);
    }

    public static void main(String as[]) {
        JFrame f = new JFrame();
        f.setBounds(500, 90, 500, 600);
        f.getContentPane().setBackground(new Color(64, 75, 85));
        JLabel h = new JLabel("Change Password");
        h.setFont(c());
        h.setForeground(new Color(243, 244, 246));
        h.setBounds(160, 5, 200, 50);
        f.add(h);
        JLabel email = new JLabel("Email:");
        email.setFont(fontit());
        email.setForeground(flt());
        email.setBounds(50, 100, 100, 50);
        f.add(email);
        JTextField emailtxt = new JTextField();
        emailtxt.setFont(fontit());
        emailtxt.setForeground(ft());
        emailtxt.setBounds(170, 100, 200, 41);
        f.add(emailtxt);
        JLabel oldpassword = new JLabel("Old Password:");
        oldpassword.setFont(fontit());
        oldpassword.setForeground(flt());
        oldpassword.setBounds(50, 150, 100, 50);
        f.add(oldpassword);
        JTextField oldpasswordtxt = new JTextField();
        oldpasswordtxt.setForeground(ft());
        oldpasswordtxt.setFont(fontit());
        oldpasswordtxt.setBounds(170, 150, 200, 41);
        f.add(oldpasswordtxt);

        JButton fbtn = new JButton("Find User");
        fbtn.setBounds(100, 250, 100, 35);
        fbtn.setBackground(new Color(37, 99, 235));
        fbtn.setForeground(new Color(255, 255, 255));
        fbtn.setFont(fontbtn());
        f.add(fbtn);
        JButton fpss = new JButton("Forget Password");
        fpss.setBounds(200, 250, 160, 35);
        fpss.setBackground(new Color(37, 99, 235));
        fpss.setForeground(new Color(255, 255, 255));
        fpss.setFont(fontbtn());
        f.add(fpss);
        JButton back = new JButton("Back");
        back.setBounds(350, 250, 100, 35);
        back.setBackground(new Color(37, 99, 235));
        back.setForeground(new Color(255, 255, 255));
        back.setFont(fontbtn());
        f.add(back);
        back.addActionListener(e -> {
            new Login();
            f.dispose();
        });

        JLabel newpassword = new JLabel("New Password:");
        newpassword.setBounds(50, 350, 100, 50);
        newpassword.setForeground(flt());
        newpassword.setFont(fontit());
        f.add(newpassword);
        JTextField newpasswordtxt = new JTextField();
        newpasswordtxt.setBounds(170, 350, 200, 41);
        newpasswordtxt.setForeground(ft());
        newpasswordtxt.setFont(fontit());
        newpasswordtxt.setEnabled(false);
        f.add(newpasswordtxt);
        JLabel confirmpassword = new JLabel("Confirm Password:");
        confirmpassword.setBounds(50, 400, 150, 50);
        confirmpassword.setFont(fontit());
        confirmpassword.setForeground(flt());
        f.add(confirmpassword);
        JTextField confirmpasswordtxt = new JTextField();
        confirmpasswordtxt.setBounds(170, 400, 200, 41);
        confirmpasswordtxt.setForeground(ft());
        confirmpasswordtxt.setFont(fontit());
        confirmpasswordtxt.setEnabled(false);
        f.add(confirmpasswordtxt);

        JButton cngbtn = new JButton("Change");
        cngbtn.setBounds(190, 500, 100, 35);
        cngbtn.setFont(fontbtn());
        cngbtn.setEnabled(false);
        cngbtn.setBackground(new Color(71, 85, 105));
        cngbtn.setForeground(new Color(156, 163, 175));
        f.add(cngbtn);

        fpss.addActionListener(e -> {
            f.dispose();
            new Forget();
        });
        fbtn.addActionListener(e -> {
            try {
                if (emailtxt.getText().equals("")) {
                    JOptionPane.showMessageDialog(emailtxt, "Username Requied");
                } else if (oldpasswordtxt.getText().equals("")) {
                    JOptionPane.showMessageDialog(oldpasswordtxt, "Password Required");
                } else {
                    String query = "SELECT Name FROM Users AS r WHERE r.email='" + emailtxt.getText() + "'AND r.password='" + oldpasswordtxt.getText() + "'";
                    PreparedStatement pstemp = Registration.cn().prepareStatement(query);
                    ResultSet rstemp = pstemp.executeQuery();
                    if (rstemp.next()) {
                        JOptionPane.showMessageDialog(fbtn, "Succesfully Founded ...");
                        newpasswordtxt.setEnabled(true);
                        confirmpasswordtxt.setEnabled(true);
                        cngbtn.setEnabled(true);
                        cngbtn.setBackground(new Color(37, 99, 235));
                        cngbtn.setForeground(Color.white);
                        pstemp.close();
                        rstemp.close();
                    } else {
                        JOptionPane.showMessageDialog(fbtn, "USer Not Find");
                    }
                }
            } catch (Exception er) {
                System.out.println(er);
            }
        });
        cngbtn.addActionListener(e -> {
            try {
                if (newpasswordtxt.getText().equals("")) {
                    JOptionPane.showMessageDialog(emailtxt, "New Password Required");
                } else if (confirmpasswordtxt.getText().equals("")) {
                    JOptionPane.showMessageDialog(oldpasswordtxt, "Confirm New Password Required");
                } else {
                    if (newpasswordtxt.getText().equals(confirmpasswordtxt.getText())) {
                        String query = "update Users set password='" + confirmpasswordtxt.getText() + "' where email='" + emailtxt.getText() + "' and password='" + oldpasswordtxt.getText() + "'";
                        PreparedStatement pstemp = Registration.cn().prepareStatement(query);
                        int a = pstemp.executeUpdate();
                        if (a > 0) {
                            JOptionPane.showMessageDialog(fbtn, "Changed Succesfully...");
                            new Login();
                            f.dispose();
                        }
                    } else {
                        JOptionPane.showMessageDialog(cngbtn, "Confirm Password Does not match");
                    }

                }
            } catch (Exception e2) {
                System.out.println(e2);
            }
        });

        f.setResizable(false);
        f.setLayout(null);
        f.setTitle("Password Changer");
        f.setVisible(true);
    }
}
