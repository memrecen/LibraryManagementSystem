package View;

import java.awt.Color;
import java.awt.Font;
import javax.swing.*;

public class StatisticsMostPage extends JPanel{
    
    public JLabel lbl1;
    public JLabel lbl2;
    public JLabel lbl3;
    public JLabel lbl4;
    public JLabel lbl5;
    public JLabel lbl6;
    
    public JTextField memberTF;
    public JTextField bookTF;
    public JTextField ssTF;
    public JTextField hsTF;
    public JTextField usTF;
    public JTextField nsTF;
    
    public JButton pdfBTN;
    
    public StatisticsMostPage(){
        this.setBounds(0, 160, 960, 600);
        this.setLayout(null);
        this.setBackground(Color.WHITE);
        
        lbl1 = new JLabel("The member who rents the most books:");
        lbl1.setBounds(65, 70, 385, 23);
        lbl1.setFont(new Font("Arial", Font.PLAIN, 20));
        
        lbl2 = new JLabel("The book that secondary school students rent the most:");
        lbl2.setBounds(65, 206, 540, 23);
        lbl2.setFont(new Font("Arial", Font.PLAIN, 20));
        
        lbl3 = new JLabel("The book that high school students rent the most:");
        lbl3.setBounds(65, 298, 540, 23);
        lbl3.setFont(new Font("Arial", Font.PLAIN, 20));
        
        lbl4 = new JLabel("The book that university students rent the most:");
        lbl4.setBounds(65, 390, 540, 23);
        lbl4.setFont(new Font("Arial", Font.PLAIN, 20));
        
        lbl5 = new JLabel("The book that non-students rent the most:");
        lbl5.setBounds(65, 482, 540, 23);
        lbl5.setFont(new Font("Arial", Font.PLAIN, 20));
        
        lbl6 = new JLabel("The most rented book:");
        lbl6.setBounds(65, 133, 222, 23);
        lbl6.setFont(new Font("Arial", Font.PLAIN, 20));
        
        
        memberTF = new JTextField("");
        memberTF.setBounds(450, 67, 430, 30);
        memberTF.setFont(new Font("Arial", Font.PLAIN, 18));
        memberTF.setEditable(false);
        
        bookTF = new JTextField("");
        bookTF.setBounds(287, 130, 593, 30);
        bookTF.setFont(new Font("Arial", Font.PLAIN, 18));
        bookTF.setEditable(false);
        
        ssTF = new JTextField("");
        ssTF.setBounds(65, 241, 540, 30);
        ssTF.setFont(new Font("Arial", Font.PLAIN, 18));
        ssTF.setEditable(false);
        
        hsTF = new JTextField("");
        hsTF.setBounds(65, 333, 540, 30);
        hsTF.setFont(new Font("Arial", Font.PLAIN, 18));
        hsTF.setEditable(false);
        
        usTF = new JTextField("");
        usTF.setBounds(65, 425, 540, 30);
        usTF.setFont(new Font("Arial", Font.PLAIN, 18));
        usTF.setEditable(false);
        
        nsTF = new JTextField("");
        nsTF.setBounds(65, 517, 540, 30);
        nsTF.setFont(new Font("Arial", Font.PLAIN, 18));
        nsTF.setEditable(false);
        
        
        pdfBTN = new JButton("PDF");
        pdfBTN.setBounds(730, 462, 150, 85);
        pdfBTN.setFont(new Font("Arial", Font.BOLD, 15));
        
        
        this.add(lbl1);
        this.add(lbl2);
        this.add(lbl3);
        this.add(lbl4);
        this.add(lbl5);
        this.add(lbl6);
        this.add(memberTF);
        this.add(bookTF);
        this.add(ssTF);
        this.add(hsTF);
        this.add(usTF);
        this.add(nsTF);
        this.add(pdfBTN);
        
        this.setVisible(true);
    }
}
