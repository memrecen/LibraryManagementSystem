package View;

import java.awt.Color;
import java.awt.Font;
import javax.swing.*;

public class LoginPage extends JPanel{
    
    public JButton loginbtn;
    public JButton registerbtn;
    public JLabel lbl;
    public JLabel lbl1;
    public JLabel lbl2;
    public JTextField userNmaeTF;
    public JPasswordField passwordPF;
    
    public JPanel panel1;
    public JPanel panel2;
    
    public LoginPage(){
        
        this.setSize(1200, 800);
        this.setLayout(null);
        
        loginbtn = new JButton("Login");
        loginbtn.setBounds(340, 515, 180, 100);
        loginbtn.setFont(new Font("Arial", Font.BOLD, 24));
        
        registerbtn = new JButton("Register");
        registerbtn.setBounds(660, 515, 180, 100);
        registerbtn.setFont(new Font("Arial", Font.BOLD, 24));
        
        lbl = new JLabel("LIBRARY MANAGEMENT SYSTEM");
        lbl.setBounds(284, 130, 650, 47);
        lbl.setFont(new Font("Arial", Font.PLAIN, 40));
        
        lbl1 = new JLabel("User Name:");
        lbl1.setBounds(340, 318, 130, 23);
        lbl1.setFont(new Font("Arial", Font.PLAIN, 23));
        
        lbl2 = new JLabel("Password:");
        lbl2.setBounds(340, 398, 130, 23);
        lbl2.setFont(new Font("Arial", Font.PLAIN, 23));
        
        userNmaeTF= new JTextField("");
        userNmaeTF.setBounds(490, 310, 350, 40);
        userNmaeTF.setFont(new Font("Arial", Font.PLAIN, 18));
        
        passwordPF = new JPasswordField("");
        passwordPF.setBounds(490, 390, 350, 40);
        passwordPF.setFont(new Font("Arial", Font.PLAIN, 18));
        
        panel1 = new JPanel();
        panel1.setBounds(0, 0, 1180, 100);
        panel1.setBackground(Color.BLUE);
        panel1.setLayout(null);
        panel1.setVisible(true);
        
        panel2 = new JPanel();
        panel2.setBounds(0, 660, 1180, 100);
        panel2.setBackground(Color.BLUE);
        panel2.setLayout(null);
        panel2.setVisible(true);
        
        
        this.add(loginbtn);
        this.add(registerbtn);
        this.add(lbl);
        this.add(lbl1);
        this.add(lbl2);
        this.add(userNmaeTF);
        this.add(passwordPF);
        this.add(panel1);
        this.add(panel2);
        
        this.setVisible(true);
    }
    
    
    
    
    
    
    
}
