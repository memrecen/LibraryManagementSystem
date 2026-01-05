package View;

import java.awt.Color;
import java.awt.Font;
import javax.swing.*;
import javax.swing.border.TitledBorder;

public class ProfilePage extends JPanel{
    
    public JLabel lbl;
    public JLabel lbl1;
    public JLabel lbl2;
    public JLabel lbl3;
    public JLabel lbl4;
    public JLabel namelbl;
    public JLabel surnamelbl;
    public JLabel tclbl;
    public JLabel birthlbl;
    
    public JTextArea infoTA;
    
    public JLabel lbl5;
    public JLabel lbl6;
    public JLabel userNamelbl;
    public JLabel emaillbl;
    
    public JButton updatebtn;
    public JButton changepassbtn;
    public JButton removeaccbtn;
    public JButton logOutbtn;
    
    public JPanel basicinfo;
    public JPanel changeableinfo;
    public JPanel buttons;
    
    
    public ProfilePage(){
        
        this.setBounds(220, 0, 960, 760);
        this.setLayout(null);
        
        lbl = new JLabel("PROFİLE");
        lbl.setBounds(65, 45, 170, 47);
        lbl.setFont(new Font("Arial", Font.PLAIN, 40));
        lbl.setForeground(Color.BLUE);
        
        lbl1 = new JLabel("Name:");
        lbl1.setBounds(15, 22, 138, 30);
        lbl1.setFont(new Font("Arial", Font.PLAIN, 20));
        lbl1.setForeground(Color.BLUE);
        
        lbl2 = new JLabel("Surname:");
        lbl2.setBounds(15, 59, 138, 30);
        lbl2.setFont(new Font("Arial", Font.PLAIN, 20));
        lbl2.setForeground(Color.BLUE);
        
        lbl3 = new JLabel("TC:");
        lbl3.setBounds(15, 96, 138, 30);
        lbl3.setFont(new Font("Arial", Font.PLAIN, 20));
        lbl3.setForeground(Color.BLUE);
        
        lbl4 = new JLabel("Date of Birth:");
        lbl4.setBounds(15, 133, 138, 30);
        lbl4.setFont(new Font("Arial", Font.PLAIN, 20));
        lbl4.setForeground(Color.BLUE);
        
        namelbl = new JLabel();
        namelbl.setBounds(135, 22, 205, 30);
        namelbl.setFont(new Font("Arial", Font.PLAIN, 20));
        
        surnamelbl = new JLabel();
        surnamelbl.setBounds(135, 59, 205, 30);
        surnamelbl.setFont(new Font("Arial", Font.PLAIN, 20));
        
        tclbl = new JLabel();
        tclbl.setBounds(135, 96, 205, 30);
        tclbl.setFont(new Font("Arial", Font.PLAIN, 20));
        
        birthlbl = new JLabel();
        birthlbl.setBounds(135, 133, 205, 30);
        birthlbl.setFont(new Font("Arial", Font.PLAIN, 20));
        
        basicinfo = new JPanel();
        basicinfo.setBounds(115, 190, 370, 180);
        TitledBorder title1 = new TitledBorder("Basic Information");
        basicinfo.setBorder(title1);
        basicinfo.setLayout(null);
        basicinfo.setVisible(true);
        
        basicinfo.add(namelbl);
        basicinfo.add(surnamelbl);
        basicinfo.add(tclbl);
        basicinfo.add(birthlbl);
        
        basicinfo.add(lbl1);
        basicinfo.add(lbl2);
        basicinfo.add(lbl3);
        basicinfo.add(lbl4);
        
        //----------------------------------------------------------------------
        
        lbl5 = new JLabel("User Name:");
        lbl5.setBounds(15, 27, 138, 30);
        lbl5.setFont(new Font("Arial", Font.PLAIN, 20));
        lbl5.setForeground(Color.BLUE);
        
        lbl6 = new JLabel("E-mail:");
        lbl6.setBounds(15, 64, 138, 30);
        lbl6.setFont(new Font("Arial", Font.PLAIN, 20));
        lbl6.setForeground(Color.BLUE);
        
        userNamelbl = new JLabel();
        userNamelbl.setBounds(135, 27, 205, 30);
        userNamelbl.setFont(new Font("Arial", Font.PLAIN, 20));
        
        emaillbl = new JLabel();
        emaillbl.setBounds(80, 64, 270, 30);
        emaillbl.setFont(new Font("Arial", Font.PLAIN, 15));
        
        changeableinfo = new JPanel();
        changeableinfo.setBounds(115, 451, 370, 125);
        TitledBorder title2 = new TitledBorder("Changeable Information");
        changeableinfo.setBorder(title2);
        changeableinfo.setLayout(null);
        changeableinfo.setVisible(true);
        
        changeableinfo.add(lbl5);
        changeableinfo.add(lbl6);
        changeableinfo.add(userNamelbl);
        changeableinfo.add(emaillbl);
        
        //----------------------------------------------------------------------
        
        updatebtn = new JButton("Update Information");
        updatebtn.setBounds(52, 31, 135, 85);
        updatebtn.setFont(new Font("Arial", Font.BOLD, 10));
        
        changepassbtn = new JButton("Change Password");
        changepassbtn.setBounds(52, 147, 135, 85);
        changepassbtn.setFont(new Font("Arial", Font.BOLD, 10));
        
        removeaccbtn = new JButton("Remove Account");
        removeaccbtn.setBounds(52, 263, 135, 85);
        removeaccbtn.setFont(new Font("Arial", Font.BOLD, 10));
        
        buttons = new JPanel();
        buttons.setBounds(599, 190, 240, 385);
        TitledBorder title3 = new TitledBorder("Options");
        buttons.setBorder(title3);
        buttons.setLayout(null);
        buttons.setVisible(true);
        
        buttons.add(updatebtn);
        buttons.add(changepassbtn);
        buttons.add(removeaccbtn);
        
        //----------------------------------------------------------------------
        
        infoTA = new JTextArea("!!! - YOU CAN CHANGE ONLY\nCHANGEABLE INFORMATION\nAND PASSWORD");
        infoTA.setBounds(578, 600, 281, 71);
        infoTA.setFont(new Font("Arial", Font.BOLD, 20));
        infoTA.setEditable(false);
        
        logOutbtn = new JButton("LOG OUT");
        logOutbtn.setBounds(115,605, 105, 75);
        logOutbtn.setFont(new Font("Arial", Font.BOLD, 15));
        
        
        
        
        this.add(lbl);
        this.add(basicinfo);
        this.add(changeableinfo);
        this.add(buttons);
        this.add(infoTA);
        this.add(logOutbtn);
        
        this.setVisible(true);
        
    }
    
    
    
    
    
}
