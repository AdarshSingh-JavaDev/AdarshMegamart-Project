package AdarshMegaMart;
import java.awt.Color;
import java.awt.Font;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDate;
import javax.swing.*;
public class Forget {
    static Font fontit(){
        Font f=new Font("Times New Roman",Font.PLAIN,15);
        return f;
    }
    static Font fontbtn(){
        Font f=new Font("Times New Roman",Font.BOLD,14);
        return f;
    }
    static Font c(){
        Font c=new Font("Times New Roman",Font.TRUETYPE_FONT,26);
        return c;
    }
    static Color flt(){
        Color f=new Color(243, 244, 246);
        return f;
    }
    static Color ft(){
        Color f=Color.BLACK;
        return f;
    }
    
    Forget(){
        main(null);
    }
   public static void main(String as[]){
         JFrame f=new JFrame();
         f.setBounds(500, 90, 500, 600);   
         f.getContentPane().setBackground(new Color(64, 75, 85));
         JLabel h=new JLabel("Forget Password");
         h.setFont(c());
         h.setForeground(new Color(243, 244, 246));
         h.setBounds(160, 5, 200, 50);
         f.add(h);
         JLabel email=new JLabel("Email:");
         email.setFont(fontit());
         email.setForeground(flt());
         email.setBounds(50, 100, 100,50);
         f.add(email);
         JTextField emailtxt=new JTextField();
         emailtxt.setFont(fontit());
         emailtxt.setForeground(ft());
         emailtxt.setBounds(190,100,200,41);
         f.add(emailtxt);
         JLabel dob=new JLabel("DOB:[yyyy-MM-dd]:");
         dob.setFont(fontit());
         dob.setForeground(flt());
         dob.setBounds(50, 150, 150,50);
         f.add(dob);
         JTextField dobtxt=new JTextField();
          dobtxt.setForeground(ft());
         dobtxt.setFont(fontit());
         dobtxt.setBounds(190, 150, 200, 41);
         f.add(dobtxt);
         
         JLabel aadhaar=new JLabel("Aadhaar No. :");
         aadhaar.setFont(fontit());
         aadhaar.setForeground(flt());
         aadhaar.setBounds(50, 200, 100,50);
         f.add(aadhaar);
         JTextField aadhaartxt=new JTextField();
         aadhaartxt.setForeground(ft());
         aadhaartxt.setFont(fontit());
         aadhaartxt.setBounds(190, 200, 200, 41);
         f.add(aadhaartxt);
         
         JButton fbtn=new JButton("Find User");
         fbtn.setBounds(150, 280, 100,35);
        fbtn.setBackground(new Color(37, 99, 235));
         fbtn.setForeground(new Color(255, 255, 255));
         fbtn.setFont(fontbtn());
         f.add(fbtn);
         JButton back=new JButton("Back");
         back.setBounds(240, 280, 100,35);
        back.setBackground(new Color(37, 99, 235));
         back.setForeground(new Color(255, 255, 255));
         back.setFont(fontbtn());
         f.add(back);
         back.addActionListener(e->{
         new PasswordChanger();
         f.dispose();
         });
         JLabel newpassword=new JLabel("New Password:");
         newpassword.setBounds(50, 350, 100,50);
         newpassword.setVisible(false);
         newpassword.setForeground(flt());
         newpassword.setFont(fontit());
         f.add(newpassword);
         JTextField newpasswordtxt=new JTextField();
         newpasswordtxt.setBounds(170, 350, 200, 41);
         newpasswordtxt.setVisible(false);
          newpasswordtxt.setForeground(ft());
          newpasswordtxt.setFont(fontit());
         newpasswordtxt.setEnabled(false);
         f.add(newpasswordtxt);
         JLabel confirmpassword=new JLabel("Confirm Password:");
         confirmpassword.setBounds(50, 400, 150,50);
         confirmpassword.setVisible(false);
         confirmpassword.setFont(fontit());
         confirmpassword.setForeground(flt());
         f.add(confirmpassword);
         JTextField confirmpasswordtxt=new JTextField();
         confirmpasswordtxt.setBounds(170, 400, 200, 41);
           confirmpasswordtxt.setVisible(false);
         confirmpasswordtxt.setForeground(ft());
          confirmpasswordtxt.setFont(fontit());
         confirmpasswordtxt.setEnabled(false);
         f.add(confirmpasswordtxt);
         
        JButton cngbtn=new JButton("Set");
         cngbtn.setBounds(190, 500, 100, 35);
         cngbtn.setVisible(false);
         cngbtn.setFont(fontbtn());
         cngbtn.setEnabled(false);
         cngbtn.setBackground(new Color(71, 85, 105));
         cngbtn.setForeground(new Color(156, 163, 175));
         f.add(cngbtn);
         
         fbtn.addActionListener(e->{
             if(emailtxt.getText().isEmpty()){
                 JOptionPane.showMessageDialog(emailtxt,"Email Required");
                 return;
             }
             if(dobtxt.getText().isEmpty()){
                 JOptionPane.showMessageDialog(dobtxt,"DOB Required");
                 return;
             }
             if(aadhaar.getText().isEmpty()){
                 JOptionPane.showMessageDialog(aadhaartxt,"Aadhaar_no is required");
                 return;
             }
             LocalDate userdate=LocalDate.parse(dobtxt.getText());
             try{
            Connection con=Registration.cn();
            PreparedStatement ps=con.prepareStatement("select s.name from Users as s where email='"+emailtxt.getText()+"'and DOB='"+userdate+"' and Aadhaar_no='"+aadhaartxt.getText()+"'");
            ResultSet rs=ps.executeQuery();
            if(rs.next()){
                newpasswordtxt.setEnabled(true);
                confirmpasswordtxt.setEnabled(true);
                cngbtn.setEnabled(true);
                newpassword.setVisible(true);
                confirmpassword.setVisible(true);
                newpasswordtxt.setVisible(true);
                confirmpasswordtxt.setVisible(true);
                cngbtn.setVisible(true);
                
              
                emailtxt.setEnabled(false);
                dobtxt.setEnabled(false);
                aadhaartxt.setEnabled(false);
                JOptionPane.showMessageDialog(fbtn,"Find Succesfully");
                fbtn.setEnabled(false);
            }
            else{
                JOptionPane.showMessageDialog(fbtn, "Record Not Found");
            }
             }
            catch (Exception w) {
                System.out.println(w.getMessage());
                JOptionPane.showMessageDialog(dobtxt, "Fill DOB Please");
             }
         });
        cngbtn.addActionListener(e->{
             if(newpasswordtxt.getText().contentEquals(confirmpasswordtxt.getText())){
                 if( confirmpasswordtxt.getText().isEmpty()){
                     JOptionPane.showMessageDialog(newpasswordtxt, "Please Enter Password");
                 }
                 else if (newpassword.getText().isEmpty()){
                  JOptionPane.showMessageDialog(newpasswordtxt, "Please Enter Password");
                 }
                 else{
             try {
                 Connection con=Registration.cn();
                 PreparedStatement ps=con.prepareStatement("update Users set Password='"+confirmpasswordtxt.getText()+"' where email='"+emailtxt.getText()+"'");
                 int i=ps.executeUpdate();
                 if(i>0){
                     JOptionPane.showMessageDialog(cngbtn, "Password Changed Succesfully");
                     new Login();
                     f.dispose();
                 }
             } catch (Exception w) {
                 System.out.println(w.getMessage());
             }
             }}
             else{
                 JOptionPane.showMessageDialog(cngbtn, "Password And confirm Password Does not match");
             }
         });
         f.setLayout(null);
         f.setTitle("Password Changer");
         f.setVisible(true);
         f.setResizable(false);
         }

                 
}

