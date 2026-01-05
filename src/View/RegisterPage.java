package View;

import java.awt.Color;
import java.awt.Font;
import java.text.DecimalFormat;
import javax.swing.*;
import javax.swing.text.DefaultFormatterFactory;
import javax.swing.text.NumberFormatter;


public class RegisterPage extends JPanel{
    
    public JLabel lbl;
    public JLabel lbl1;
    public JLabel lbl2;
    public JLabel lbl3;
    public JLabel lbl4;
    public JLabel lbl5;
    public JLabel lbl6;
    public JLabel lbl7;
    
    public JTextField nameTF;
    public JTextField surnameTF;
    public JTextField userNameTF;
    public JTextField tcTF;
    public JTextField gmailTF;
    public JTextField passwordTF;
    
    public JSpinner dayJS;
    public JSpinner monthJS;
    public JSpinner yearJS;
    
    public JButton registerBTN;
    public JButton backBTN;
    
    public JPanel lpanel;
    public JPanel rpanel;
    
    
    public RegisterPage(){
        
        this.setSize(1200, 800);
        this.setLayout(null);
        
        lbl = new JLabel("ADMINISTRATOR REGISTRATION");
        lbl.setBounds(271, 95, 650, 47);
        lbl.setFont(new Font("Arial", Font.PLAIN, 40));
        
        lbl1 = new JLabel("Name:");
        lbl1.setBounds(384, 203, 130, 23);
        lbl1.setFont(new Font("Arial", Font.BOLD, 20));
        
        lbl2 = new JLabel("Surname:");
        lbl2.setBounds(384, 253, 130, 23);
        lbl2.setFont(new Font("Arial", Font.BOLD, 20));
        
        lbl3 = new JLabel("Date of Birth:");
        lbl3.setBounds(384, 303, 130, 23);
        lbl3.setFont(new Font("Arial", Font.BOLD, 20));
        
        lbl4 = new JLabel("TC:");
        lbl4.setBounds(384, 353, 130, 23);
        lbl4.setFont(new Font("Arial", Font.BOLD, 20));
        
        lbl5 = new JLabel("E-mail:");
        lbl5.setBounds(384, 403, 130, 23);
        lbl5.setFont(new Font("Arial", Font.BOLD, 20));
        
        lbl6 = new JLabel("User Name:");
        lbl6.setBounds(384, 453, 130, 23);
        lbl6.setFont(new Font("Arial", Font.BOLD, 20));
        
        lbl7 = new JLabel("Password:");
        lbl7.setBounds(384, 503, 130, 23);
        lbl7.setFont(new Font("Arial", Font.BOLD, 20));
        
        nameTF = new JTextField();
        nameTF.setBounds(514, 200, 275, 30);
        nameTF.setFont(new Font("Arial", Font.PLAIN, 18));
        
        surnameTF = new JTextField();
        surnameTF.setBounds(514, 250, 275, 30);
        surnameTF.setFont(new Font("Arial", Font.PLAIN, 18));
        
        tcTF = new JTextField();
        tcTF.setBounds(514, 350, 275, 30);
        tcTF.setFont(new Font("Arial", Font.PLAIN, 18));
        
        gmailTF = new JTextField();
        gmailTF.setBounds(514, 400, 275, 30);
        gmailTF.setFont(new Font("Arial", Font.PLAIN, 18));
        
        userNameTF = new JTextField();
        userNameTF.setBounds(514, 450, 275, 30);
        userNameTF.setFont(new Font("Arial", Font.PLAIN, 18));
        
        passwordTF = new JTextField();
        passwordTF.setBounds(514, 500, 275, 30);
        passwordTF.setFont(new Font("Arial", Font.PLAIN, 18));
        
        SpinnerNumberModel model1 = new SpinnerNumberModel(31,1,31,1);
        dayJS = new JSpinner(model1);
        dayJS.setBounds(515, 300, 50, 30);
        
        SpinnerNumberModel model2 = new SpinnerNumberModel(12,1,12,1);
        monthJS = new JSpinner(model2);
        monthJS.setBounds(602, 300, 50, 30);
        
        DecimalFormat decimalFormat = new DecimalFormat();
        decimalFormat.setGroupingUsed(false);
        
        NumberFormatter numberFormatter = new NumberFormatter(decimalFormat);
        numberFormatter.setValueClass(Integer.class);
        numberFormatter.setMinimum(1900);
        numberFormatter.setMaximum(2024);
        
        SpinnerNumberModel model3 = new SpinnerNumberModel(2024,1900,2024,1);
        yearJS = new JSpinner(model3);
        yearJS.setBounds(679, 300, 100, 30);
        
        JSpinner.NumberEditor editor = new JSpinner.NumberEditor(yearJS);
        editor.getTextField().setFormatterFactory(new DefaultFormatterFactory(numberFormatter));
        yearJS.setEditor(editor);
        
        registerBTN = new JButton("Register");
        registerBTN.setBounds(605, 600, 150, 75);
        registerBTN.setFont(new Font("Arial", Font.BOLD, 24));
        
        backBTN = new JButton("Back");
        backBTN.setBounds(425, 600, 150, 75);
        backBTN.setFont(new Font("Arial", Font.BOLD, 24));
        
        lpanel = new JPanel();
        lpanel.setBounds(0, 0, 270, 760);
        lpanel.setBackground(Color.BLUE);
        lpanel.setLayout(null);
        lpanel.setVisible(true);
        
        rpanel = new JPanel();
        rpanel.setBounds(910, 0, 270, 760);
        rpanel.setBackground(Color.BLUE);
        rpanel.setLayout(null);
        rpanel.setVisible(true);
        
        
        this.add(lbl);
        this.add(lbl1);
        this.add(lbl2);
        this.add(lbl3);
        this.add(lbl4);
        this.add(lbl5);
        this.add(lbl6);
        this.add(lbl7);
        
        this.add(nameTF);
        this.add(surnameTF);
        this.add(tcTF);
        this.add(gmailTF);
        this.add(userNameTF);
        this.add(passwordTF);
        
        this.add(dayJS);
        this.add(monthJS);
        this.add(yearJS);
        
        this.add(registerBTN);
        this.add(backBTN);
        
        this.add(lpanel);
        this.add(rpanel);
        
        this.setVisible(false);
        
    }
    
    
    
}
