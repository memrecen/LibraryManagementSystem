package View;

import java.awt.Color;
import java.awt.Font;
import javax.swing.*;

public class BEditFrame extends JFrame{
    
    public JLabel lbl;
    public JLabel lbl1;
    public JLabel lbl2;
    public JLabel lbl3;
    public JLabel lbl4;
    public JLabel lbl5;
    public JLabel lbl6;
    public JLabel lbl7;
    public JLabel lbl9;
    
    public JTextField bTitleTF;
    public JTextField bAuthorTF;
    public JTextField releaseYearTF;
    public JTextField NumofPageTF;
    public JTextField stockTF;
    public JTextField bidTF;
    
    public JComboBox bGenreCB;
    
    public JTextArea prefaceTA;
    public JScrollPane tasp;
    
    public JPanel panel;
    public JPanel panel1;
    
    public JButton editBTN;
    
    public BEditFrame(){
        
        this.setTitle("Book Edit");
        this.setSize(800, 600);
        this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        this.setLayout(null);
        this.setResizable(false);
        
        lbl = new JLabel("BOOK EDIT");
        lbl.setBounds(274, 31, 235, 47);
        lbl.setFont(new Font("Arial", Font.PLAIN, 40));
        lbl.setForeground(Color.WHITE);
        
        lbl1 = new JLabel("Book Title:");
        lbl1.setBounds(39, 124, 167, 23);
        lbl1.setFont(new Font("Arial", Font.PLAIN, 20));
        lbl1.setForeground(Color.BLUE);
        
        lbl2 = new JLabel("Book Author:");
        lbl2.setBounds(39, 193, 167, 23);
        lbl2.setFont(new Font("Arial", Font.PLAIN, 20));
        lbl2.setForeground(Color.BLUE);
        
        lbl3 = new JLabel("Release Year:");
        lbl3.setBounds(39, 262, 167, 23);
        lbl3.setFont(new Font("Arial", Font.PLAIN, 20));
        lbl3.setForeground(Color.BLUE);
        
        lbl4 = new JLabel("Book Genre:");
        lbl4.setBounds(39, 331, 167, 23);
        lbl4.setFont(new Font("Arial", Font.PLAIN, 20));
        lbl4.setForeground(Color.BLUE);
        
        lbl5 = new JLabel("Number of Page:");
        lbl5.setBounds(39, 400, 167, 23);
        lbl5.setFont(new Font("Arial", Font.PLAIN, 20));
        lbl5.setForeground(Color.BLUE);
        
        lbl6 = new JLabel("Stock:");
        lbl6.setBounds(39, 469, 167, 23);
        lbl6.setFont(new Font("Arial", Font.PLAIN, 20));
        lbl6.setForeground(Color.BLUE);
        
        lbl7 = new JLabel("Preface(Optional):");
        lbl7.setBounds(392, 124, 240, 23);
        lbl7.setFont(new Font("Arial", Font.PLAIN, 20));
        lbl7.setForeground(Color.BLUE);
        
        
        bTitleTF = new JTextField();
        bTitleTF.setBounds(39, 155, 300, 23);
        bTitleTF.setFont(new Font("Arial", Font.PLAIN, 18));
        
        bAuthorTF = new JTextField();
        bAuthorTF.setBounds(39, 224, 300, 23);
        bAuthorTF.setFont(new Font("Arial", Font.PLAIN, 18));
        
        releaseYearTF = new JTextField();
        releaseYearTF.setBounds(39, 293, 300, 23);
        releaseYearTF.setFont(new Font("Arial", Font.PLAIN, 18));
        
        NumofPageTF = new JTextField();
        NumofPageTF.setBounds(39, 431, 300, 23);
        NumofPageTF.setFont(new Font("Arial", Font.PLAIN, 18));
        
        stockTF = new JTextField();
        stockTF.setBounds(39, 500, 300, 23);
        stockTF.setFont(new Font("Arial", Font.PLAIN, 18));
        
        
        bGenreCB = new JComboBox<>(new String[]{"Memoir book","Research-Review book","Science book","Biography book","Comic book","Book of essays","Literature book",
            "Educational book","Philosophy book","The book of youth","Travel book","Storybook","Hobby book","Review book","Business Economics-Law book",
            "Personal Development book","The fairy tale book","The humor book","The story book","The crime book","Psychology book","The novel book","Health book",
            "Art - Design book","Art- Music book","The book of Cinema History","Interview book","Poetry book","History book","Cookbooks"});
        bGenreCB.setBounds(39, 362, 250, 30);
        
        
        prefaceTA = new JTextArea();
        prefaceTA.setFont(new Font("Arial", Font.PLAIN, 15));
        prefaceTA.setLineWrap(true);
        prefaceTA.setWrapStyleWord(true);
        
        tasp = new JScrollPane(prefaceTA);
        tasp.setBounds(392, 155, 350, 276);
        
        
        editBTN =new JButton("Edit");
        editBTN.setBounds(592,445, 150, 85);
        editBTN.setFont(new Font("Arial", Font.BOLD, 20));
        
        
        panel = new JPanel();
        panel.setBounds(0, 0, 784, 110);
        panel.setBackground(Color.BLUE);
        panel.setLayout(null);
        panel.setVisible(true);
        
        panel.add(lbl);
        
        
        lbl9 = new JLabel("Book ID:");
        lbl9.setBounds(26, 4, 80, 23);
        lbl9.setFont(new Font("Arial", Font.PLAIN, 20));
        lbl9.setForeground(Color.WHITE);
        
        bidTF = new JTextField("");
        bidTF.setBounds(16, 31, 100, 30);
        bidTF.setFont(new Font("Arial", Font.PLAIN, 18));
        bidTF.setEditable(false);
        
        panel1 = new JPanel();
        panel1.setBounds(392, 461, 130, 69);
        panel1.setBackground(Color.BLUE);
        panel1.setLayout(null);
        panel1.setVisible(true);
        
        panel1.add(lbl9);
        panel1.add(bidTF);
        
        
        
        this.add(bTitleTF);
        this.add(bAuthorTF);
        this.add(releaseYearTF);
        this.add(bGenreCB);
        this.add(NumofPageTF);
        this.add(stockTF);
        this.add(tasp);
        
        this.add(editBTN);
        
        this.add(lbl1);
        this.add(lbl2);
        this.add(lbl3);
        this.add(lbl4);
        this.add(lbl5);
        this.add(lbl6);
        this.add(lbl7);
        
        this.add(panel);
        this.add(panel1);
        
        this.setVisible(false);
    }
    
    
}
