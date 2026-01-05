package View;

import java.awt.Color;
import java.awt.Font;
import javax.swing.*;

public class MainPage extends JPanel{
    
    public JLabel lbl1;
    public JLabel lbl2;
    public JLabel lbl3;
    public JButton profilbtn;
    public JButton addbookbtn;
    public JButton booksbtn;
    public JButton adduserbtn;
    public JButton usersbtn;
    public JButton statisticsbtn;
    
    public JPanel leftPanel;
        
    
    public MainPage(){
        this.setSize(1200,800);
        this.setLayout(null);
        
        leftPanel = new JPanel();
        leftPanel.setBounds(0, 0, 220, 800);
        leftPanel.setLayout(null);
        leftPanel.setBackground(Color.BLUE);
        
        lbl1 = new JLabel("LIBRARY");
        lbl1.setBounds(35, 20, 150, 25);
        lbl1.setFont(new Font("Arial", Font.BOLD, 20));
        lbl1.setForeground(Color.WHITE);
        
        lbl2 = new JLabel("MANAGEMENT");
        lbl2.setBounds(35, 45, 150, 25);
        lbl2.setFont(new Font("Arial", Font.BOLD, 20));
        lbl2.setForeground(Color.WHITE);
        
        lbl3 = new JLabel("SYSTEM");
        lbl3.setBounds(35, 70, 150, 25);
        lbl3.setFont(new Font("Arial", Font.BOLD, 20));
        lbl3.setForeground(Color.WHITE);
        
        profilbtn = new JButton("Profile");
        profilbtn.setBounds(35, 110, 150, 85);
        profilbtn.setFont(new Font("Arial", Font.BOLD, 15));
        profilbtn.setBackground(Color.LIGHT_GRAY);
        
        addbookbtn = new JButton("Add Book");
        addbookbtn.setBounds(35, 215, 150, 85);
        addbookbtn.setFont(new Font("Arial", Font.BOLD, 15));
        addbookbtn.setBackground(Color.WHITE);
        
        booksbtn = new JButton("Books");
        booksbtn.setBounds(35, 320, 150, 85);
        booksbtn.setFont(new Font("Arial", Font.BOLD, 15));
        booksbtn.setBackground(Color.WHITE);
        
        adduserbtn = new JButton("Add Member");
        adduserbtn.setBounds(35, 425, 150, 85);
        adduserbtn.setFont(new Font("Arial", Font.BOLD, 15));
        adduserbtn.setBackground(Color.WHITE);
        
        usersbtn = new JButton("Members");
        usersbtn.setBounds(35, 530, 150, 85);
        usersbtn.setFont(new Font("Arial", Font.BOLD, 15));
        usersbtn.setBackground(Color.WHITE);
        
        statisticsbtn = new JButton("Statistics");
        statisticsbtn.setBounds(35, 635, 150, 85);
        statisticsbtn.setFont(new Font("Arial", Font.BOLD, 15));
        statisticsbtn.setBackground(Color.WHITE);
        
        leftPanel.add(lbl1);
        leftPanel.add(lbl2);
        leftPanel.add(lbl3);
        leftPanel.add(profilbtn);
        leftPanel.add(addbookbtn);
        leftPanel.add(booksbtn);
        leftPanel.add(adduserbtn);
        leftPanel.add(usersbtn);    
        leftPanel.add(statisticsbtn);
        leftPanel.setVisible(true);
        
        
        this.add(leftPanel);
        
        this.setVisible(false);
        
    }
    
    
    
    
    
}
