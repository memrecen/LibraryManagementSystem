package View;

import java.awt.Color;
import java.awt.Font;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumnModel;

public class MInfoFrame extends JFrame{
    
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
    public JLabel lbl12;
    
    public JLabel mNameLBL;
    public JLabel mSurnameLBL;
    public JLabel mTcLBL;
    public JLabel mDobLBL;
    public JLabel mEduStatusLBL;
    public JLabel midLBL;
    public JLabel mPhoneNumberLBL;
    public JLabel mFineLBL;
    public JLabel mGenderLBL;
    
    public JTable booksTable;
    public JScrollPane tableSP;
    public DefaultTableModel model;
    
    public JButton payBTN;
    
    public JPanel panel;
    
    public MInfoFrame(){
        
        this.setTitle("Member Information");
        this.setSize(800, 600);
        this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        this.setLayout(null);
        this.setResizable(false);
        
        lbl = new JLabel("MEMBER INFORMATION");
        lbl.setBounds(152, 31, 480, 47);
        lbl.setFont(new Font("Arial", Font.PLAIN, 40));
        lbl.setForeground(Color.WHITE);
        
        lbl1 = new JLabel("Name:");
        lbl1.setBounds(79, 179, 65, 23);
        lbl1.setFont(new Font("Arial", Font.PLAIN, 20));
        lbl1.setForeground(Color.BLUE);
        
        lbl2 = new JLabel("Surname:");
        lbl2.setBounds(79, 225, 95, 23);
        lbl2.setFont(new Font("Arial", Font.PLAIN, 20));
        lbl2.setForeground(Color.BLUE);
        
        lbl3 = new JLabel("TC:");
        lbl3.setBounds(79, 271, 37, 23);
        lbl3.setFont(new Font("Arial", Font.PLAIN, 20));
        lbl3.setForeground(Color.BLUE);
        
        lbl4 = new JLabel("Date of Birth:");
        lbl4.setBounds(79, 317, 130, 23);
        lbl4.setFont(new Font("Arial", Font.PLAIN, 20));
        lbl4.setForeground(Color.BLUE);
        
        lbl5 = new JLabel("Edu. Status:");
        lbl5.setBounds(414, 225, 117, 23);
        lbl5.setFont(new Font("Arial", Font.PLAIN, 20));
        lbl5.setForeground(Color.BLUE);
        
        lbl6 = new JLabel("ID:");
        lbl6.setBounds(414, 179, 30, 23);
        lbl6.setFont(new Font("Arial", Font.PLAIN, 20));
        lbl6.setForeground(Color.BLUE);
        
        lbl7 = new JLabel("Phone Number:");
        lbl7.setBounds(414, 271, 150, 23);
        lbl7.setFont(new Font("Arial", Font.PLAIN, 20));
        lbl7.setForeground(Color.BLUE);
        
        lbl8 = new JLabel("Fine:");
        lbl8.setBounds(79, 397, 45, 23);
        lbl8.setFont(new Font("Arial", Font.PLAIN, 20));
        lbl8.setForeground(Color.BLUE);
        
        lbl12 = new JLabel("Gender:");
        lbl12.setBounds(414, 317, 131, 23);
        lbl12.setFont(new Font("Arial", Font.PLAIN, 20));
        lbl12.setForeground(Color.BLUE);
        
        
        mNameLBL = new JLabel();
        mNameLBL.setBounds(144, 179, 235, 23);
        mNameLBL.setFont(new Font("Arial", Font.PLAIN, 20));
        
        mSurnameLBL = new JLabel();
        mSurnameLBL.setBounds(174, 225, 205, 23);
        mSurnameLBL.setFont(new Font("Arial", Font.PLAIN, 20));
        
        mTcLBL = new JLabel();
        mTcLBL.setBounds(116, 271, 263, 23);
        mTcLBL.setFont(new Font("Arial", Font.PLAIN, 20));
        
        mDobLBL = new JLabel();
        mDobLBL.setBounds(209, 317, 170, 23);
        mDobLBL.setFont(new Font("Arial", Font.PLAIN, 20));
        
        mEduStatusLBL = new JLabel();
        mEduStatusLBL.setBounds(531, 225, 183, 23);
        mEduStatusLBL.setFont(new Font("Arial", Font.PLAIN, 20));
        
        midLBL = new JLabel();
        midLBL.setBounds(444, 179, 270, 23);
        midLBL.setFont(new Font("Arial", Font.PLAIN, 20));
        
        mPhoneNumberLBL = new JLabel();
        mPhoneNumberLBL.setBounds(564, 271, 150, 23);
        mPhoneNumberLBL.setFont(new Font("Arial", Font.PLAIN, 20));
        
        mFineLBL = new JLabel("0");
        mFineLBL.setBounds(124, 397, 120, 23);
        mFineLBL.setFont(new Font("Arial", Font.PLAIN, 20));
        
        mGenderLBL = new JLabel();
        mGenderLBL.setBounds(495, 317, 128, 23);
        mGenderLBL.setFont(new Font("Arial", Font.PLAIN, 20));
        
//----------------------------------------------------------------------------------------------
        
        lbl9 = new JLabel("All books rented:");
        lbl9.setBounds(79, 363, 162, 23);
        lbl9.setFont(new Font("Arial", Font.PLAIN, 20));
        lbl9.setForeground(Color.BLUE);
        
        model = new DefaultTableModel(new String[]{"Book ID","Book Title","Book Author","Due Date",},0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        booksTable = new JTable(model);
        booksTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        
        TableColumnModel columnModel = booksTable.getColumnModel();
        
        columnModel.getColumn(0).setPreferredWidth(50);
        columnModel.getColumn(1).setPreferredWidth(173);
        columnModel.getColumn(2).setPreferredWidth(170);
        columnModel.getColumn(3).setPreferredWidth(80);
        
        booksTable.getTableHeader().setResizingAllowed(false);
        booksTable.getTableHeader().setReorderingAllowed(false);
        
        tableSP = new JScrollPane(booksTable);
        tableSP.setBounds(241, 363, 473, 99);
        
        

        panel = new JPanel();
        panel.setBounds(0, 0, 784, 110);
        panel.setBackground(Color.BLUE);
        panel.setLayout(null);
        panel.setVisible(true);
        
        panel.add(lbl);
        
        
        payBTN =new JButton("Pay Fine");
        payBTN.setBounds(79,432, 130, 30);
        payBTN.setFont(new Font("Arial", Font.PLAIN, 18));
        
        
        
        
        
        this.add(lbl1);
        this.add(lbl2);
        this.add(lbl3);
        this.add(lbl4);
        this.add(lbl5);
        this.add(lbl6);
        this.add(lbl7);
        this.add(lbl8);
        this.add(lbl12);
        this.add(mNameLBL);
        this.add(mSurnameLBL);
        this.add(mTcLBL);
        this.add(mDobLBL);
        this.add(mEduStatusLBL);
        this.add(midLBL);
        this.add(mPhoneNumberLBL);
        this.add(mFineLBL);
        this.add(mGenderLBL);
        this.add(tableSP);
        
        this.add(payBTN);
        
        this.add(lbl9);
        
        this.add(panel);
        
        this.setVisible(false);
    }
    
    
}
