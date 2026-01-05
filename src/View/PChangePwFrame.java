package View;

import java.awt.Color;
import java.awt.Font;
import javax.swing.*;

public class PChangePwFrame extends JFrame{
    
    public JPanel panel;
    
    public JLabel lbl;
    public JLabel lbl1;
    public JLabel lbl2;
    public JLabel lbl3;
    
    public JTextField oldPwTF;
    public JTextField newPwTF;
    public JTextField againNewPwTF;
    
    public JButton changebtn;
    
    public PChangePwFrame(){
        
        this.setTitle("Change Password");
        this.setSize(800, 600);
        this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        this.setLayout(null);
        this.setResizable(false);
        
        
        lbl = new JLabel("CHANGE PASSWORD");
        lbl.setBounds(182, 36, 420, 47);
        lbl.setFont(new Font("Arial", Font.PLAIN, 40));
        lbl.setForeground(Color.WHITE);
        
        lbl1 = new JLabel("Old Password:");
        lbl1.setBounds(162, 190, 153, 23);
        lbl1.setFont(new Font("Arial", Font.PLAIN, 20));
        
        lbl2 = new JLabel("New Password:");
        lbl2.setBounds(162, 256, 153, 23);
        lbl2.setFont(new Font("Arial", Font.PLAIN, 20));
        
        lbl3 = new JLabel("Again New Password:");
        lbl3.setBounds(103, 322, 212, 23);
        lbl3.setFont(new Font("Arial", Font.PLAIN, 20));
        
        
        oldPwTF = new JTextField("");
        oldPwTF.setBounds(321, 187, 300, 30);
        oldPwTF.setFont(new Font("Arial", Font.PLAIN, 18));
        
        newPwTF = new JTextField("");
        newPwTF.setBounds(321, 253, 300, 30);
        newPwTF.setFont(new Font("Arial", Font.PLAIN, 18));
        
        againNewPwTF = new JTextField("");
        againNewPwTF.setBounds(321, 319, 300, 30);
        againNewPwTF.setFont(new Font("Arial", Font.PLAIN, 18));
        
        
        changebtn = new JButton("Change");
        changebtn.setBounds(317,411, 150, 85);
        changebtn.setFont(new Font("Arial", Font.BOLD, 20));
        
        
        panel = new JPanel();
        panel.setBounds(0, 0, 784, 120);
        panel.setBackground(Color.BLUE);
        panel.setLayout(null);
        panel.setVisible(true);
        
        
        panel.add(lbl);
        
        
        this.add(lbl1);
        this.add(lbl2);
        this.add(lbl3);
        this.add(oldPwTF);
        this.add(newPwTF);
        this.add(againNewPwTF);
        this.add(changebtn);
        this.add(panel);
        
        
        this.setVisible(false);
    }
    
    
}
