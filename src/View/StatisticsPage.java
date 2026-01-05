package View;

import java.awt.Color;
import java.awt.Font;
import javax.swing.*;

public class StatisticsPage extends JPanel{
    
    public JLabel lbl;
    public JButton booksBTN;
    public JButton membersBTN;
    public JButton mostBTN;
    
    public StatisticsPage(){
        
        this.setBounds(220, 0, 960, 760);
        this.setLayout(null);
        
        lbl = new JLabel("STATISTICS");
        lbl.setBounds(65, 45, 250, 47);
        lbl.setFont(new Font("Arial", Font.PLAIN, 40));
        lbl.setForeground(Color.BLUE);
        
        mostBTN = new JButton("The most rented-those who rent");
        mostBTN.setBounds(0, 120, 320, 40);
        mostBTN.setFont(new Font("Arial", Font.BOLD, 15));
        mostBTN.setBackground(Color.WHITE);
        
        booksBTN = new JButton("Books");
        booksBTN.setBounds(320, 120, 320, 40);
        booksBTN.setFont(new Font("Arial", Font.BOLD, 15));
        booksBTN.setBackground(Color.LIGHT_GRAY);
        
        membersBTN = new JButton("Members");
        membersBTN.setBounds(640, 120, 320, 40);
        membersBTN.setFont(new Font("Arial", Font.BOLD, 15));
        membersBTN.setBackground(Color.LIGHT_GRAY);
        
        this.add(mostBTN);
        this.add(booksBTN);
        this.add(membersBTN);
        this.add(lbl);
        
        this.setVisible(false);
    }
    
    
    
    
    
    
}
