package View;

import java.awt.Color;
import java.awt.Font;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumnModel;

public class BRentFrame extends JFrame{
    
    public JLabel lbl;
    public JLabel lbl1;
    public JLabel lbl2;
    public JLabel lbl3;
    public JLabel graceLBL;
    
    public JLabel choosenBookLbl;
    
    public JTextField memberTF;
    
    public JTable memberTable;
    public JScrollPane tableSP;
    public DefaultTableModel model;
    
    public JPanel panel;
    
    public JButton rentBTN;
    public JButton searchBTN;
    public JButton refreshBTN;
    
    public BRentFrame(){
        
        this.setTitle("Book Rent");
        this.setSize(800, 600);
        this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        this.setLayout(null);
        this.setResizable(false);
        
        lbl = new JLabel("BOOK RENT");
        lbl.setBounds(259, 31, 265, 47);
        lbl.setFont(new Font("Arial", Font.PLAIN, 40));
        lbl.setForeground(Color.WHITE);
        
        lbl1 = new JLabel("The choosen book:");
        lbl1.setBounds(123, 160, 190, 23);
        lbl1.setFont(new Font("Arial", Font.PLAIN, 20));
        lbl1.setForeground(Color.BLUE);
        
        lbl2 = new JLabel("Choose the member who will rent the book:");
        lbl2.setBounds(123, 230, 415, 23);
        lbl2.setFont(new Font("Arial", Font.PLAIN, 20));
        lbl2.setForeground(Color.BLUE);
        
        lbl3 = new JLabel("ID or Name:");
        lbl3.setBounds(25, 266, 100, 23);
        lbl3.setFont(new Font("Arial", Font.PLAIN, 17));
        lbl3.setForeground(Color.BLUE);
        
        graceLBL = new JLabel();
        graceLBL.setBounds(295, 160, 200, 23);
        graceLBL.setFont(new Font("Arial", Font.PLAIN, 18));
        
        choosenBookLbl = new JLabel();
        choosenBookLbl.setBounds(123, 195, 500, 23);
        choosenBookLbl.setFont(new Font("Arial", Font.PLAIN, 20));
        
        memberTF = new JTextField("");
        memberTF.setBounds(123, 266, 340, 30);
        memberTF.setFont(new Font("Arial", Font.PLAIN, 18));
        
        rentBTN =new JButton("Rent");
        rentBTN.setBounds(578,427, 150, 85);
        rentBTN.setFont(new Font("Arial", Font.BOLD, 20));
        
        searchBTN =new JButton("Search");
        searchBTN.setBounds(463,266, 75, 30);
        searchBTN.setFont(new Font("Arial", Font.BOLD, 10));
        
        refreshBTN =new JButton("Refresh");
        refreshBTN.setBounds(563,266, 75, 30);
        refreshBTN.setFont(new Font("Arial", Font.BOLD, 10));
        
        model = new DefaultTableModel(new String[]{"ID","Member Name","Member Surname"},0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        memberTable = new JTable(model);
        memberTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        
        TableColumnModel columnModel = memberTable.getColumnModel();
        
        columnModel.getColumn(0).setPreferredWidth(50);
        columnModel.getColumn(1).setPreferredWidth(190);
        columnModel.getColumn(2).setPreferredWidth(150);
        
        memberTable.getTableHeader().setResizingAllowed(false);
        memberTable.getTableHeader().setReorderingAllowed(false);
        
        tableSP = new JScrollPane(memberTable);
        tableSP.setBounds(123, 302, 415, 210);
        
        panel = new JPanel();
        panel.setBounds(0, 0, 784, 110);
        panel.setBackground(Color.BLUE);
        panel.setLayout(null);
        panel.setVisible(true);
        
        panel.add(lbl);
        
        this.add(lbl1);
        this.add(lbl2);
        this.add(lbl3);
        this.add(choosenBookLbl);
        this.add(graceLBL);
        this.add(memberTF);
        this.add(rentBTN);
        this.add(searchBTN);
        this.add(refreshBTN);
        this.add(tableSP);
        
        this.add(panel);
        
        this.setVisible(false);
    }
    
    
}