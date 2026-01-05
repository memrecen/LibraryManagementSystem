package View;

import java.awt.Color;
import java.awt.Font;
import javax.swing.*;

public class AddBookPage extends JPanel{
    
    public JLabel lbl;
    public JLabel lbl1;
    public JLabel lbl2;
    public JLabel lbl3;
    public JLabel lbl4;
    public JLabel lbl5;
    public JLabel lbl6;
    public JLabel lbl7;
    
    public JButton addbtn;
    
    public JTextField bnameTF;
    public JTextField bauthorTF;
    public JTextField releaseYearTF;
    public JTextField numberOfPagesTF;
    public JTextField stockTF;
    
    public JComboBox bGenreCB;
    
    public JTextArea prefaceTA;
    
    public JPanel lpanel;
    public JPanel rpanel;
    
    public JScrollPane sp;
    
    public AddBookPage(){
        
        this.setBounds(220, 0, 960, 760);
        this.setLayout(null);
        
        lbl = new JLabel("ADD BOOK");
        lbl.setBounds(65, 45, 215, 47);
        lbl.setFont(new Font("Arial", Font.PLAIN, 40));
        lbl.setForeground(Color.BLUE);
        
        lbl1 = new JLabel("Book Title:");
        lbl1.setBounds(39, 233, 173, 23);
        lbl1.setFont(new Font("Arial", Font.PLAIN, 20));
        
        lbl2 = new JLabel("Book Author:");
        lbl2.setBounds(39, 276, 173, 23);
        lbl2.setFont(new Font("Arial", Font.PLAIN, 20));
        
        lbl3 = new JLabel("Release Year:");
        lbl3.setBounds(39, 319, 173, 23);
        lbl3.setFont(new Font("Arial", Font.PLAIN, 20));
        
        lbl4 = new JLabel("Book Genre:");
        lbl4.setBounds(39, 362, 173, 23);
        lbl4.setFont(new Font("Arial", Font.PLAIN, 20));
        
        lbl5 = new JLabel("Number of Pages:");
        lbl5.setBounds(39, 405, 173, 23);
        lbl5.setFont(new Font("Arial", Font.PLAIN, 20));
        
        lbl6 = new JLabel("Stock:");
        lbl6.setBounds(39, 448, 173, 23);
        lbl6.setFont(new Font("Arial", Font.PLAIN, 20));
        
        lbl7 = new JLabel("Preface(Optional):");
        lbl7.setBounds(633, 166, 300, 23);
        lbl7.setFont(new Font("Arial", Font.PLAIN, 20));
        
        bnameTF = new JTextField("");
        bnameTF.setBounds(13, 30, 364, 30);
        bnameTF.setFont(new Font("Arial", Font.PLAIN, 18));
        
        bauthorTF = new JTextField("");
        bauthorTF.setBounds(13, 73, 364, 30);
        bauthorTF.setFont(new Font("Arial", Font.PLAIN, 18));
        
        releaseYearTF = new JTextField("");
        releaseYearTF.setBounds(13, 116, 364, 30);
        releaseYearTF.setFont(new Font("Arial", Font.PLAIN, 18));
        
        bGenreCB = new JComboBox<>(new String[]{"Memoir book","Research-Review book","Science book","Biography book","Comic book","Book of essays","Literature book",
            "Educational book","Philosophy book","The book of youth","Travel book","Storybook","Hobby book","Review book","Business Economics-Law book",
            "Personal Development book","The fairy tale book","The humor book","The story book","The crime book","Psychology book","The novel book","Health book",
            "Art - Design book","Art- Music book","The book of Cinema History","Interview book","Poetry book","History book","Cookbooks"});
        bGenreCB.setBounds(13, 159, 364, 30);
        
        numberOfPagesTF = new JTextField("");
        numberOfPagesTF.setBounds(13, 202, 364, 30);
        numberOfPagesTF.setFont(new Font("Arial", Font.PLAIN, 18));
        
        stockTF = new JTextField("");
        stockTF.setBounds(13, 245, 364, 30);
        stockTF.setFont(new Font("Arial", Font.PLAIN, 18));
        
        prefaceTA = new JTextArea();
        prefaceTA.setFont(new Font("Arial", Font.PLAIN, 15));
        prefaceTA.setLineWrap(true);
        prefaceTA.setWrapStyleWord(true);
        
        sp = new JScrollPane(prefaceTA);
        sp.setBounds(7, 9, 291, 288);
        
        addbtn = new JButton("ADD");
        addbtn.setBounds(405, 561, 150, 85);
        addbtn.setFont(new Font("Arial", Font.BOLD, 20));
        
        lpanel = new JPanel();
        lpanel.setBounds(212, 200, 390, 305);
        lpanel.setLayout(null);
        lpanel.setBackground(Color.BLUE);
        lpanel.setVisible(true);
        
        rpanel = new JPanel();
        rpanel.setBounds(633, 200, 305, 305);
        rpanel.setBackground(Color.BLUE);
        rpanel.setLayout(null);
        rpanel.setVisible(true);
        
        lpanel.add(bnameTF);
        lpanel.add(bauthorTF);
        lpanel.add(releaseYearTF);
        lpanel.add(bGenreCB);
        lpanel.add(numberOfPagesTF);
        lpanel.add(stockTF);
        
        rpanel.add(sp);
        
        
        
        
        this.add(lbl);
        this.add(lbl1);
        this.add(lbl2);
        this.add(lbl3);
        this.add(lbl4);
        this.add(lbl5);
        this.add(lbl6);
        this.add(lbl7);
        
        this.add(lpanel);
        this.add(rpanel);
        
        this.add(addbtn);
        
        
        
        this.setVisible(false);
    }
    
    
    
}
