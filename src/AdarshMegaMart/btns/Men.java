package AdarshMegaMart.btns;

import javax.swing.*;
import AdarshMegaMart.AdarshMegamart;
import java.awt.*;

public class Men {
    private static String msg; 
    public Men() {
        main(null);
    }
    public Men(String Email) {
        this.msg=Email;
        main(null);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {

            JFrame frame = new JFrame("Mens Field");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setExtendedState(JFrame.MAXIMIZED_BOTH);

            // Top Bar with Back Button
            JPanel topBar = new JPanel(new FlowLayout(FlowLayout.LEFT));
            JButton back = new JButton("⬅ Back");
            topBar.add(back);
            back.setBorder(BorderFactory.createLineBorder(Color.black, 2));
            back.setBackground(new Color(212, 175, 55));
            back.setForeground(Color.WHITE);
            back.setFocusPainted(false);
            back.setBorderPainted(false);
            back.setFont(new Font("Segoe UI", Font.BOLD, 14));
            back.setBorder(BorderFactory.createEmptyBorder(6, 25, 6, 25));
            frame.add(topBar, BorderLayout.NORTH);

            back.addActionListener(e -> {
                frame.dispose();
                new AdarshMegamart(msg);
            });

            // Scrollable Panel
            JPanel cardContainer = new JPanel();
            cardContainer.setLayout(new GridLayout(0, 4, 20, 20)); // 4 cards per row
            cardContainer.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
            topBar.setBackground(new Color(90, 87, 92));
            cardContainer.setBackground(new Color(115, 112, 116));
            JScrollPane scrollPane = new JScrollPane(cardContainer);
            scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
            scrollPane.getVerticalScrollBar().setUnitIncrement(12);
            frame.add(scrollPane, BorderLayout.CENTER);

            // Create 20 Cards
                int j=1;
            for (int i = 1; i <= 20; i++) {
                String imgPath = "/AdarshMegaMart/btns/assets/men/men" + i + ".jpg";
                if (i < 9) {
                    JPanel card = createCard("Fancy Shirts " + i, "₹ " + (699 + i * 15), imgPath);
                    cardContainer.add(card);
                    card.setBackground(new Color(201, 200, 201));
                } else {
                    JPanel card = createCard("Stylish Jeans " + j, "₹ " + (699 + i * 15), imgPath);
                    cardContainer.add(card);
                    card.setBackground(new Color(201, 200, 201));
                    j++;
                }
            }

            frame.setVisible(true);
        });
    }

    // Method to Create One Card
    public static JPanel createCard(String name, String price, String imgpath) {

        JPanel card = new JPanel();
        card.setLayout(null);
        card.setPreferredSize(new Dimension(200, 300));
        card.setBackground(new Color(245, 245, 245));
        card.setBorder(BorderFactory.createLineBorder(Color.GRAY, 2));

        // Image
        ImageIcon img = resizeImage(imgpath, 290, 180);
        JLabel imgLabel = new JLabel(img);
        imgLabel.setBounds(10, 10, 290, 180);
        card.add(imgLabel);

        // Card size
        card.setPreferredSize(new Dimension(240, 330));

        // Name
        JLabel nameLabel = new JLabel(name);
        nameLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        nameLabel.setBounds(20, 200, 160, 25);
        card.add(nameLabel);

        // Price
        JLabel priceLabel = new JLabel(price);
        priceLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        priceLabel.setForeground(Color.RED);
        priceLabel.setBounds(20, 220, 100, 30);
        card.add(priceLabel);

       // Add to Cart button
        JButton cartBtn = new JButton("Add to Cart");
        cartBtn.setBounds(35, 265, 100, 30);
        card.add(cartBtn);
        cartBtn.addActionListener(e->{
           if(msg.isEmpty())
                 JOptionPane.showMessageDialog(cartBtn,"Please Log In To Use Cart ");
            else
                 JOptionPane.showMessageDialog(cartBtn, "Item Added Succesfully");
        });

        // Buy Now button
        JButton buyBtn = new JButton("Buy Now");
        buyBtn.setBounds(170, 265, 100, 30);
        card.add(buyBtn);
        buyBtn.addActionListener(e->{
            if(msg.isEmpty()){
                JOptionPane.showMessageDialog(buyBtn, "Please Log In To Buy");
            }
            else{
                int Choice = JOptionPane.showConfirmDialog(buyBtn, "Click Yes", "Want To Place Order ?", JOptionPane.YES_NO_OPTION);
                if (Choice == JOptionPane.YES_OPTION) {
                    JOptionPane.showMessageDialog(buyBtn, "Order Placed Succesfully");
                }
            }
        }); 

        return card;
    }

    public static ImageIcon resizeImage(String path, int width, int height) {
    ImageIcon icon = new ImageIcon(Men.class.getResource(path));
    Image img = icon.getImage();
    Image newImg = img.getScaledInstance(width, height, Image.SCALE_SMOOTH);
    return new ImageIcon(newImg);
}
}
