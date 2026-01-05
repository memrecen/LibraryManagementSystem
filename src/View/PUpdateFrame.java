package View;

import java.awt.Color;
import java.awt.Font;
import javax.swing.*;

public class PUpdateFrame extends JFrame{
    
    public JPanel panel;
    
    public JLabel lbl;
    public JLabel lbl1;
    public JLabel lbl2;
    public JLabel lbl3;
    
    public JTextField newUserNameTF;
    public JTextField newEmailTF;
    
    public JButton updatebtn;
    
    
    public PUpdateFrame(){
        
        this.setTitle("Update Information");
        this.setSize(800, 600);
        this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        this.setLayout(null);
        this.setResizable(false);
        
        lbl = new JLabel("UPDATE INFORMATION");
        lbl.setBounds(167, 36, 480, 47);
        lbl.setFont(new Font("Arial", Font.PLAIN, 40));
        lbl.setForeground(Color.WHITE);
        
        lbl1 = new JLabel("New Username:");
        lbl1.setBounds(162, 187, 153, 23);
        lbl1.setFont(new Font("Arial", Font.PLAIN, 20));
        
        lbl2 = new JLabel("New E-mail:");
        lbl2.setBounds(162, 256, 153, 23);
        lbl2.setFont(new Font("Arial", Font.PLAIN, 20));
        
        lbl3 = new JLabel("!!! - Just enter the information you want to change.");
        lbl3.setBounds(150, 329, 483, 23);
        lbl3.setFont(new Font("Arial", Font.PLAIN, 20));
        
        
        newUserNameTF = new JTextField("");
        newUserNameTF.setBounds(321, 187, 300, 30);
        newUserNameTF.setFont(new Font("Arial", Font.PLAIN, 18));
        
        newEmailTF = new JTextField("");
        newEmailTF.setBounds(321, 253, 300, 30);
        newEmailTF.setFont(new Font("Arial", Font.PLAIN, 18));
        
        
        updatebtn = new JButton("Update");
        updatebtn.setBounds(317,411, 150, 85);
        updatebtn.setFont(new Font("Arial", Font.BOLD, 20));
        
        
        panel = new JPanel();
        panel.setBounds(0, 0, 784, 120);
        panel.setBackground(Color.BLUE);
        panel.setLayout(null);
        panel.setVisible(true);
        
        panel.add(lbl);
        
        
        
        
        
        
        this.add(lbl1);
        this.add(lbl2);
        this.add(lbl3);
        this.add(newUserNameTF);
        this.add(newEmailTF);
        this.add(updatebtn);
        this.add(panel);
        
        this.setVisible(false);
    }
    
    
}
