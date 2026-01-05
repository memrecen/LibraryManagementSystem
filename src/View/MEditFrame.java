package View;

import java.awt.Color;
import java.awt.Font;
import java.text.DecimalFormat;
import javax.swing.*;
import javax.swing.text.DefaultFormatterFactory;
import javax.swing.text.NumberFormatter;

public class MEditFrame extends JFrame{
    
    public JLabel lbl;
    public JLabel lbl1;
    public JLabel lbl2;
    public JLabel lbl3;
    public JLabel lbl4;
    public JLabel lbl5;
    public JLabel lbl6;
    public JLabel lbl7;
    public JLabel lbl8;
    
    public JTextField mNameTF;
    public JTextField mSurnameTF;
    public JTextField mtcTF;
    public JTextField phoneNumberTF;
    public JTextField midTF;
    
    public JSpinner dayJS;
    public JSpinner monthJS;
    public JSpinner yearJS;
    
    public JComboBox eduStatusCB;
    
    public JRadioButton mRBTN;
    public JRadioButton fRBTN;
    
    public JButton editBTN;
    
    public JPanel panel;
    public JPanel panel1;
    
    
    public MEditFrame(){
        
        this.setTitle("Member Edit");
        this.setSize(800, 600);
        this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        this.setLayout(null);
        this.setResizable(false);
        
        lbl = new JLabel("MEMBER EDIT");
        lbl.setBounds(242, 31, 300, 47);
        lbl.setFont(new Font("Arial", Font.PLAIN, 40));
        lbl.setForeground(Color.WHITE);
        
        lbl1 = new JLabel("Member Name:");
        lbl1.setBounds(113, 161, 183, 23);
        lbl1.setFont(new Font("Arial", Font.PLAIN, 20));
        lbl1.setForeground(Color.BLUE);
        
        lbl2 = new JLabel("Member Surname:");
        lbl2.setBounds(113, 204, 183, 23);
        lbl2.setFont(new Font("Arial", Font.PLAIN, 20));
        lbl2.setForeground(Color.BLUE);
        
        lbl3 = new JLabel("Member TC:");
        lbl3.setBounds(113, 247, 183, 23);
        lbl3.setFont(new Font("Arial", Font.PLAIN, 20));
        lbl3.setForeground(Color.BLUE);
        
        lbl4 = new JLabel("Date of Birth:");
        lbl4.setBounds(113, 290, 183, 23);
        lbl4.setFont(new Font("Arial", Font.PLAIN, 20));
        lbl4.setForeground(Color.BLUE);
        
        lbl5 = new JLabel("Phone Number:");
        lbl5.setBounds(113, 333, 183, 23);
        lbl5.setFont(new Font("Arial", Font.PLAIN, 20));
        lbl5.setForeground(Color.BLUE);
        
        lbl6 = new JLabel("Educational Status:");
        lbl6.setBounds(113, 376, 183, 23);
        lbl6.setFont(new Font("Arial", Font.PLAIN, 20));
        lbl6.setForeground(Color.BLUE);
        
        lbl7 = new JLabel("Gender:");
        lbl7.setBounds(515, 376, 80, 23);
        lbl7.setFont(new Font("Arial", Font.PLAIN, 20));
        lbl7.setForeground(Color.BLUE);
        
        
        mNameTF = new JTextField();
        mNameTF.setBounds(301, 158, 370, 30);
        mNameTF.setFont(new Font("Arial", Font.PLAIN, 18));
        
        mSurnameTF = new JTextField();
        mSurnameTF.setBounds(301, 201, 370, 30);
        mSurnameTF.setFont(new Font("Arial", Font.PLAIN, 18));
        
        mtcTF = new JTextField();
        mtcTF.setBounds(301, 244, 370, 30);
        mtcTF.setFont(new Font("Arial", Font.PLAIN, 18));
        
        phoneNumberTF = new JTextField();
        phoneNumberTF.setBounds(301, 330, 370, 30);
        phoneNumberTF.setFont(new Font("Arial", Font.PLAIN, 18));
        
        SpinnerNumberModel model1 = new SpinnerNumberModel(31,1,31,1);
        dayJS = new JSpinner(model1);
        dayJS.setBounds(301, 287, 70, 30);
        
        SpinnerNumberModel model2 = new SpinnerNumberModel(12,1,12,1);
        monthJS = new JSpinner(model2);
        monthJS.setBounds(436, 287, 70, 30);
        
        DecimalFormat decimalFormat = new DecimalFormat();
        decimalFormat.setGroupingUsed(false);
        NumberFormatter numberFormatter = new NumberFormatter(decimalFormat);
        numberFormatter.setValueClass(Integer.class);
        numberFormatter.setMinimum(1900);
        numberFormatter.setMaximum(2024);
        
        SpinnerNumberModel model3 = new SpinnerNumberModel(2024,1900,2024,1);
        yearJS = new JSpinner(model3);
        yearJS.setBounds(571, 287, 100, 30);
        
        JSpinner.NumberEditor editor = new JSpinner.NumberEditor(yearJS);
        editor.getTextField().setFormatterFactory(new DefaultFormatterFactory(numberFormatter));
        yearJS.setEditor(editor);
        
        eduStatusCB = new JComboBox<>(new String[]{"Secondary School","High School","University","Not a Student"});
        eduStatusCB.setBounds(301, 373, 200, 30);
        
        mRBTN = new JRadioButton("Male",true);
        mRBTN.setBounds(595, 376, 80, 23);
        mRBTN.setFont(new Font("Arial", Font.PLAIN, 18));
        
        fRBTN = new JRadioButton("Female");
        fRBTN.setBounds(595, 403, 100, 23);
        fRBTN.setFont(new Font("Arial", Font.PLAIN, 18));
        
        ButtonGroup bg = new ButtonGroup();
        bg.add(mRBTN);
        bg.add(fRBTN);
        
        
        editBTN =new JButton("Edit");
        editBTN.setBounds(351,416, 150, 85);
        editBTN.setFont(new Font("Arial", Font.BOLD, 20));
        
        panel = new JPanel();
        panel.setBounds(0, 0, 784, 110);
        panel.setBackground(Color.BLUE);
        panel.setLayout(null);
        panel.setVisible(true);
        
        panel.add(lbl);
        
        
        lbl8 = new JLabel("Member ID:");
        lbl8.setBounds(7, 8, 115, 23);
        lbl8.setFont(new Font("Arial", Font.PLAIN, 20));
        lbl8.setForeground(Color.WHITE);
        
        midTF = new JTextField();
        midTF.setBounds(122, 5, 100, 30);
        midTF.setFont(new Font("Arial", Font.PLAIN, 18));
        midTF.setEditable(false);
        
        panel1 = new JPanel();
        panel1.setBounds(113, 416, 230, 40);
        panel1.setBackground(Color.BLUE);
        panel1.setLayout(null);
        panel1.setVisible(true);
        
        panel1.add(lbl8);
        panel1.add(midTF);
        
        
        
        this.add(lbl1);
        this.add(lbl2);
        this.add(lbl3);
        this.add(lbl4);
        this.add(lbl5);
        this.add(lbl6);
        this.add(lbl7);
        this.add(mNameTF);
        this.add(mSurnameTF);
        this.add(mtcTF);
        this.add(phoneNumberTF);
        this.add(dayJS);
        this.add(monthJS);
        this.add(yearJS);
        this.add(eduStatusCB);
        this.add(mRBTN);
        this.add(fRBTN);
        this.add(editBTN);
        this.add(panel);
        this.add(panel1);
        
        
        
        this.setVisible(false);
    }
    
    
}
