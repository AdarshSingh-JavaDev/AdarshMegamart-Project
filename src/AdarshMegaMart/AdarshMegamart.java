package AdarshMegaMart;

import javax.swing.*;

import AdarshMegaMart.btns.*;

import java.awt.*;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;

public class AdarshMegamart {

    static private String msg = "";

    public AdarshMegamart() {
        main(null);
    }

    public AdarshMegamart(String Email) {
        this.msg = Email;
        main(null);
    }

    public static void main(String[] args) {
        JFrame f = new JFrame("Adarsh MegaMart");
        JPanel panel = new JPanel();
        ImageIcon icon = new ImageIcon(AdarshMegamart.class.getResource("/AdarshMegamart/logo.png"));
        f.setIconImage(icon.getImage());
        JPanel navbar = new JPanel();
        navbar.setLayout(new FlowLayout(FlowLayout.LEFT, 20, 10));
        navbar.setBounds(0, 0, 1348, 50);
        navbar.setBackground(new Color(230, 230, 230));
        // 🔹 Add buttons
        String[] items = {
            "Men", "Women", "Kids", "Footwear",
            "Beauty Products", "Toys", "Grocery", "Kitchen Items"
        };
        for (String text : items) {

            JButton btn = new JButton(text);
            btn.setFocusPainted(false);
            btn.setBorderPainted(false);
            btn.setBackground(new Color(240, 240, 240));
            btn.setFont(new Font("Segoe UI", Font.BOLD, 13));
            navbar.add(btn);
            btn.addActionListener(e -> {
                // close current page
                Timer t = new Timer(500, e2 -> {
                    f.dispose();
                });
                t.start();

                switch (text) {
                    case "Men" ->
                        new Men(msg);
                    case "Women" ->
                        new Women(msg);
                    case "Kids" ->
                        new Kids(msg);
                    case "Footwear" ->
                        new Footwear(msg);
                    case "Beauty Products" ->
                        new beautyProducts(msg);
                    case "Toys" ->
                        new Toys(msg);
                    case "Grocery" ->
                        new Grocery(msg);
                    case "Kitchen Items" ->
                        new KitchenItems(msg);
                }
            });

        }

        // Add search field inside navbar
        JTextField searchField = new JTextField("Search...");
        searchField.setBounds(880, 10, 170, 30);
        searchField.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                // When user clicks inside the box
                if (searchField.getText().equals("Search...")) {
                    searchField.setText(""); // clear it
                }
            }

            @Override
            public void focusLost(FocusEvent e) {
                // When user clicks away and text is empty
                if (searchField.getText().isEmpty()) {
                    searchField.setText("Search here...");
                }
            }
        });
        JButton searchButton = new JButton("🔍");
        searchButton.setBounds(1060, 10, 50, 30);
        searchButton.addActionListener(e -> {
            if (searchField.getText().toLowerCase().contains("women")) {
                f.dispose();
                new Women(msg);
            } else if (searchField.getText().toLowerCase().contains("men")) {
                f.dispose();
                new Men(msg);
            } else if (searchField.getText().toLowerCase().contains("kid")) {
                f.dispose();
                new Kids(msg);
            } else if (searchField.getText().toLowerCase().contains("toy")) {
                f.dispose();
                new Toys(msg);
            } else if (searchField.getText().toLowerCase().contains("beauty")) {
                f.dispose();
                new beautyProducts(msg);
            } else if (searchField.getText().toLowerCase().contains("kitchen")) {
                f.dispose();
                new KitchenItems(msg);
            } else if (searchField.getText().toLowerCase().contains("grocery")) {
                f.dispose();
                new Grocery();
            } else if (searchField.getText().toLowerCase().contains("footwear")) {
                f.dispose();
                new Footwear(msg);
            } else {
                JOptionPane.showMessageDialog(searchField, "Sorry Item Cannot Be Found");
                searchField.setText("Search here...");
            }
        });
        JButton pay = new JButton("Pay");
        pay.setBackground(new Color(230, 230, 230));
        pay.setBounds(1125, 10, 70, 30);
        f.add(pay);
         if (msg.isEmpty()) 
             pay.setEnabled(false);
         else 
             pay.setEnabled(true);
        JButton cart = new JButton("Cart");
        cart.setBackground(new Color(230, 230, 230));
        cart.setBounds(1190, 10, 70, 30);
        f.add(cart);
         if(msg.isEmpty())
            cart.setEnabled(false);
         else
             cart.setEnabled(true);
        JButton loginbtn = new JButton();
        if (msg.isEmpty()) {
            loginbtn.setText("Sign In");
        } else {
            loginbtn.setText(msg.substring(0, 2).toUpperCase());
        }
        loginbtn.setBounds(1260, 10, 75, 30);
        loginbtn.setBackground(new Color(230, 230, 230));
        f.add(loginbtn);
        f.add(searchField);
        f.add(searchButton);
        f.add(navbar);
        JLabel banner = new JLabel();
        banner.setBounds(10, 0, 1330, 696);

        try {
            ImageIcon icon1 = new ImageIcon(
                    AdarshMegamart.class.getResource("/AdarshMegamart/logo.png"));
            Image scaled = icon1.getImage().getScaledInstance(1330, 696, Image.SCALE_SMOOTH);
            banner.setIcon(new ImageIcon(scaled));
            JPanel categories = new JPanel(new GridLayout(2, 4, 20, 20));

        } catch (Exception e) {
            System.out.println("Image Not Found! -> " + e.getMessage());
        }

        f.add(banner, BorderLayout.CENTER);
        JPanel footer = new JPanel();
        footer.setBounds(0, 705, 1350, 40);
        footer.setBackground(Color.DARK_GRAY);
        footer.add(new JLabel("<html><font color='white'>© 2026 Adarsh MegaMart</font></html>"));
        f.add(footer);
        // Events=>
        loginbtn.addActionListener(e -> {
            if (msg.isEmpty()) {
                f.dispose();
                new Login();
            } else {
                UIManager.put("OptionPane.yesButtonText", "LOG OUT");
                UIManager.put("OptionPane.noButtonText", "OK");
                int result = JOptionPane.showConfirmDialog(loginbtn, msg, "Your Profile", JOptionPane.YES_NO_OPTION);

                if (result == JOptionPane.YES_OPTION) {
                    new AdarshMegamart("");
                    f.dispose();
                }
            }
        });
        cart.addActionListener(e -> {
            if(msg.isEmpty())
            cart.setEnabled(false);
            else
            JOptionPane.showMessageDialog(cart, "Sorry We are Working On It");
                
        });
        pay.addActionListener(e -> {
                JFrame g = new JFrame();
                g.setBounds(1130,100,200,200);
                ImageIcon img = Footwear.resizeImage("/AdarshMegaMart/btns/assets/Footwear/QR.jpg", 200, 160);
                JLabel imgLabel = new JLabel(img);
                imgLabel.setBounds(0, 0, 170, 170);
                g.setBackground(new Color(230, 230, 230));
                g.add(imgLabel);
                g.setLayout(new BorderLayout()); 
                g.setVisible(true);
                g.setResizable(false);

        });

        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        JScrollPane scrollPane = new JScrollPane(panel);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        f.setExtendedState(JFrame.MAXIMIZED_BOTH);
        f.add(scrollPane);
        f.setVisible(true);

    }
}
