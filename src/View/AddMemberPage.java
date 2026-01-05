package View;

import java.awt.Color;
import java.awt.Font;
import java.text.DecimalFormat;
import javax.swing.*;
import javax.swing.text.DefaultFormatterFactory;
import javax.swing.text.NumberFormatter;

public class AddMemberPage extends JPanel{
    
    public JLabel lbl;
    public JLabel lbl1;
    public JLabel lbl2;
    public JLabel lbl3;
    public JLabel lbl4;
    public JLabel lbl5;
    public JLabel lbl6;
    public JLabel lbl7;
    public JLabel lbl8;
    public JLabel lbl9;
    
    public JTextField mNameTF;
    public JTextField mSurnameTF;
    public JTextField mtcTF;
    public JTextField phoneNumberTF;
    public JTextField midTF;
    
    public JSpinner dayJS;
    public JSpinner monthJS;
    public JSpinner yearJS;
    
    public JRadioButton mRBTN;
    public JRadioButton fRBTN;
    public ButtonGroup bg;
    
    public JComboBox eduStatusCB;
    
    public JPanel panel1;
    public JPanel panel2;
    
    public JButton addbtn;
    public JButton refreshBTN;
    
    public AddMemberPage(){
        
        this.setBounds(220, 0, 960, 760);
        this.setLayout(null);
        
        lbl = new JLabel("ADD MEMBER");
        lbl.setBounds(65, 45, 300, 47);
        lbl.setFont(new Font("Arial", Font.PLAIN, 40));
        lbl.setForeground(Color.BLUE);
        
        lbl1 = new JLabel("Member Name:");
        lbl1.setBounds(200, 220, 183, 23);
        lbl1.setFont(new Font("Arial", Font.PLAIN, 20));
        
        lbl2 = new JLabel("Member Surname:");
        lbl2.setBounds(200, 263, 183, 23);
        lbl2.setFont(new Font("Arial", Font.PLAIN, 20));
        
        lbl3 = new JLabel("Member TC:");
        lbl3.setBounds(200, 306, 183, 23);
        lbl3.setFont(new Font("Arial", Font.PLAIN, 20));
        
        lbl4 = new JLabel("Date of Birth:");
        lbl4.setBounds(200, 349, 183, 23);
        lbl4.setFont(new Font("Arial", Font.PLAIN, 20));
        
        lbl5 = new JLabel("Phone Number:");
        lbl5.setBounds(200, 392, 183, 23);
        lbl5.setFont(new Font("Arial", Font.PLAIN, 20));
        
        lbl6 = new JLabel("Educational Status:");
        lbl6.setBounds(200, 435, 183, 23);
        lbl6.setFont(new Font("Arial", Font.PLAIN, 20));
        
        lbl7 = new JLabel("New Member ID:");
        lbl7.setBounds(25, 18, 159, 23);
        lbl7.setFont(new Font("Arial", Font.PLAIN, 20));
        lbl7.setForeground(Color.WHITE);
        
        lbl8 = new JLabel("!!! - It will appear after adding.");
        lbl8.setBounds(221, 606, 288, 23);
        lbl8.setFont(new Font("Arial", Font.PLAIN, 20));
        
        lbl9 = new JLabel("Gender:");
        lbl9.setBounds(383, 479, 80, 23);
        lbl9.setFont(new Font("Arial", Font.PLAIN, 20));
        
        mNameTF = new JTextField();
        mNameTF.setBounds(5, 10, 370, 30);
        mNameTF.setFont(new Font("Arial", Font.PLAIN, 18));
        
        mSurnameTF = new JTextField();
        mSurnameTF.setBounds(5, 53, 370, 30);
        mSurnameTF.setFont(new Font("Arial", Font.PLAIN, 18));
        
        mtcTF = new JTextField();
        mtcTF.setBounds(5, 96, 370, 30);
        mtcTF.setFont(new Font("Arial", Font.PLAIN, 18));
        
        phoneNumberTF = new JTextField();
        phoneNumberTF.setBounds(5, 182, 370, 30);
        phoneNumberTF.setFont(new Font("Arial", Font.PLAIN, 18));
        
        midTF = new JTextField();
        midTF.setBounds(190, 15, 170, 30);
        midTF.setFont(new Font("Arial", Font.PLAIN, 18));
        midTF.setEditable(false);
        
        SpinnerNumberModel model1 = new SpinnerNumberModel(31,1,31,1);
        dayJS = new JSpinner(model1);
        dayJS.setBounds(5, 139, 70, 30);
        
        SpinnerNumberModel model2 = new SpinnerNumberModel(12,1,12,1);
        monthJS = new JSpinner(model2);
        monthJS.setBounds(140, 139, 70, 30);
        
        DecimalFormat decimalFormat = new DecimalFormat();
        decimalFormat.setGroupingUsed(false);
        NumberFormatter numberFormatter = new NumberFormatter(decimalFormat);
        numberFormatter.setValueClass(Integer.class);
        numberFormatter.setMinimum(1900);
        numberFormatter.setMaximum(2024);
        
        SpinnerNumberModel model3 = new SpinnerNumberModel(2024,1900,2024,1);
        yearJS = new JSpinner(model3);
        yearJS.setBounds(275, 139, 100, 30);
        
        JSpinner.NumberEditor editor = new JSpinner.NumberEditor(yearJS);
        editor.getTextField().setFormatterFactory(new DefaultFormatterFactory(numberFormatter));
        yearJS.setEditor(editor);
        
        eduStatusCB = new JComboBox<>(new String[]{"Secondary School","High School","University","Not a Student"});
        eduStatusCB.setBounds(90, 225, 200, 30);
        
        mRBTN = new JRadioButton("Male",true);
        mRBTN.setBounds(475, 479, 80, 23);
        mRBTN.setFont(new Font("Arial", Font.PLAIN, 18));
        
        fRBTN = new JRadioButton("Female");
        fRBTN.setBounds(560, 479, 100, 23);
        fRBTN.setFont(new Font("Arial", Font.PLAIN, 18));
        
        bg = new ButtonGroup();
        bg.add(mRBTN);
        bg.add(fRBTN);
        
        panel1 = new JPanel();
        panel1.setBounds(383, 207, 379, 265);
        panel1.setLayout(null);
        panel1.setBackground(Color.BLUE);
        panel1.setVisible(true);
        
        panel1.add(mNameTF);
        panel1.add(mSurnameTF);
        panel1.add(mtcTF);
        panel1.add(phoneNumberTF);
        panel1.add(dayJS);
        panel1.add(monthJS);
        panel1.add(yearJS);
        panel1.add(eduStatusCB);
        
        panel2 = new JPanel();
        panel2.setBounds(175, 547, 379, 59);
        panel2.setLayout(null);
        panel2.setBackground(Color.BLUE);
        panel2.setVisible(true);
        
        panel2.add(lbl7);
        panel2.add(midTF);
        
        addbtn = new JButton("ADD");
        addbtn.setBounds(612, 547, 150, 59);
        addbtn.setFont(new Font("Arial", Font.BOLD, 20));
        
        refreshBTN = new JButton("REFRESH");
        refreshBTN.setBounds(612, 629, 150, 59);
        refreshBTN.setFont(new Font("Arial", Font.BOLD, 20));
        
        
        this.add(lbl);
        this.add(lbl1);
        this.add(lbl2);
        this.add(lbl3);
        this.add(lbl4);
        this.add(lbl5);
        this.add(lbl6);
        this.add(lbl8);
        this.add(lbl9);
        
        this.add(mRBTN);
        this.add(fRBTN);
        
        this.add(panel1);
        this.add(panel2);
        
        this.add(addbtn);
        this.add(refreshBTN);
        
        this.setVisible(false);
    }
    
    
    
    
    
    
}
