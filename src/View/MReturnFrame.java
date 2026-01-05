package View;

import java.awt.Color;
import java.awt.Font;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumnModel;

public class MReturnFrame extends JFrame{
    
    public JLabel lbl;
    public JLabel lbl1;
    public JLabel lbl2;
    
    public JLabel choosenMemberLBL;
    
    public JTable booksTable;
    public JScrollPane tableSP;
    public DefaultTableModel model;
    
    public JButton returnBTN;
    
    public JPanel panel;
    
    public MReturnFrame(){
        
        this.setTitle("Book Return");
        this.setSize(800, 600);
        this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        this.setLayout(null);
        this.setResizable(false);
        
        lbl = new JLabel("BOOK RETURN");
        lbl.setBounds(239, 31, 305, 47);
        lbl.setFont(new Font("Arial", Font.PLAIN, 40));
        lbl.setForeground(Color.WHITE);
        
        lbl1 = new JLabel("The choosen member:");
        lbl1.setBounds(123, 177, 216, 23);
        lbl1.setFont(new Font("Arial", Font.PLAIN, 20));
        lbl1.setForeground(Color.BLUE);
        
        lbl2 = new JLabel("Choose the book which will return:");
        lbl2.setBounds(123, 253, 332, 23);
        lbl2.setFont(new Font("Arial", Font.PLAIN, 20));
        lbl2.setForeground(Color.BLUE);
        
        choosenMemberLBL = new JLabel();
        choosenMemberLBL.setBounds(339, 177, 300, 23);
        choosenMemberLBL.setFont(new Font("Arial", Font.PLAIN, 20));
        
        model = new DefaultTableModel(new String[]{"Book ID","Book Title","Book Author","Due Date"},0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        booksTable = new JTable(model);
        booksTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        
        TableColumnModel columnModel = booksTable.getColumnModel();
        
        columnModel.getColumn(0).setPreferredWidth(50);
        columnModel.getColumn(1).setPreferredWidth(193);
        columnModel.getColumn(2).setPreferredWidth(193);
        columnModel.getColumn(3).setPreferredWidth(80);
        
        booksTable.getTableHeader().setResizingAllowed(false);
        booksTable.getTableHeader().setReorderingAllowed(false);
        
        tableSP = new JScrollPane(booksTable);
        tableSP.setBounds(123, 281, 516, 120);
        
        returnBTN =new JButton("Return");
        returnBTN.setBounds(489,441, 150, 85);
        returnBTN.setFont(new Font("Arial", Font.BOLD, 20));
        
        panel = new JPanel();
        panel.setBounds(0, 0, 784, 110);
        panel.setBackground(Color.BLUE);
        panel.setLayout(null);
        panel.setVisible(true);
        
        panel.add(lbl);
        
        
        this.add(lbl1);
        this.add(lbl2);
        this.add(choosenMemberLBL);
        this.add(tableSP);
        this.add(returnBTN);
        this.add(panel);
        
        
        
        this.setVisible(false);
    }
    
    
}
