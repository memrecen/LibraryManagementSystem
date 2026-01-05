package View;

import java.awt.Color;
import java.awt.Font;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumnModel;

public class BInfoFrame extends JFrame{
    
    public JLabel lbl;
    public JLabel lbl1;
    public JLabel lbl2;
    public JLabel lbl3;
    public JLabel lbl4;
    public JLabel lbl5;
    public JLabel lbl6;
    public JLabel lbl7;
    public JLabel lbl8;
    
    
    public JLabel bTitleLbl;
    public JLabel bAuthorLbl;
    public JLabel releaseYearLbl;
    public JLabel bGenreLbl;
    public JLabel NumofPageLbl;
    public JLabel stockLbl;
    
    public JTextArea prefaceTA;
    public JScrollPane tasp;
    
    public JTable rentTable;
    public JScrollPane tablesp;
    public DefaultTableModel model;
    
    public JPanel panel;
    
    
    
    public BInfoFrame(){
        
        this.setTitle("Book Information");
        this.setSize(800, 600);
        this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        this.setLayout(null);
        this.setResizable(false);
        
        lbl = new JLabel("BOOK INFORMATION");
        lbl.setBounds(182, 31, 420, 47);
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
        
        lbl7 = new JLabel("Preface:");
        lbl7.setBounds(392, 124, 167, 23);
        lbl7.setFont(new Font("Arial", Font.PLAIN, 20));
        lbl7.setForeground(Color.BLUE);
        
        lbl8 = new JLabel("Member who rent the book:");
        lbl8.setBounds(392, 400, 285, 23);
        lbl8.setFont(new Font("Arial", Font.PLAIN, 20));
        lbl8.setForeground(Color.BLUE);
        
        
        bTitleLbl = new JLabel();
        bTitleLbl.setBounds(39, 155, 300, 23);
        bTitleLbl.setFont(new Font("Arial", Font.PLAIN, 20));
        
        bAuthorLbl = new JLabel();
        bAuthorLbl.setBounds(39, 224, 300, 23);
        bAuthorLbl.setFont(new Font("Arial", Font.PLAIN, 20));
        
        releaseYearLbl = new JLabel();
        releaseYearLbl.setBounds(39, 293, 300, 23);
        releaseYearLbl.setFont(new Font("Arial", Font.PLAIN, 20));
        
        bGenreLbl = new JLabel();
        bGenreLbl.setBounds(39, 362, 300, 23);
        bGenreLbl.setFont(new Font("Arial", Font.PLAIN, 20));
        
        NumofPageLbl = new JLabel();
        NumofPageLbl.setBounds(39, 431, 300, 23);
        NumofPageLbl.setFont(new Font("Arial", Font.PLAIN, 20));
        
        stockLbl = new JLabel();
        stockLbl.setBounds(39, 500, 300, 23);
        stockLbl.setFont(new Font("Arial", Font.PLAIN, 20));
        
        
        prefaceTA = new JTextArea();
        prefaceTA.setFont(new Font("Arial", Font.PLAIN, 15));
        prefaceTA.setLineWrap(true);
        prefaceTA.setWrapStyleWord(true);
        prefaceTA.setEditable(false);
        
        tasp = new JScrollPane(prefaceTA);
        tasp.setBounds(392, 155, 350, 237);
        
        
        model = new DefaultTableModel(new String[]{"ID","Member Name Surname","Rent Date"},0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        rentTable = new JTable(model);
        rentTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        
        TableColumnModel columnModel = rentTable.getColumnModel();
        
        columnModel.getColumn(0).setPreferredWidth(50);
        columnModel.getColumn(1).setPreferredWidth(200);
        columnModel.getColumn(2).setPreferredWidth(100);
        
        rentTable.getTableHeader().setResizingAllowed(false);
        rentTable.getTableHeader().setReorderingAllowed(false);
        
        tablesp = new JScrollPane(rentTable);
        tablesp.setBounds(392, 431, 350, 99);
        
        
        panel = new JPanel();
        panel.setBounds(0, 0, 784, 110);
        panel.setBackground(Color.BLUE);
        panel.setLayout(null);
        panel.setVisible(true);
        
        
        panel.add(lbl);
        
        
        this.add(bTitleLbl);
        this.add(bAuthorLbl);
        this.add(releaseYearLbl);
        this.add(bGenreLbl);
        this.add(NumofPageLbl);
        this.add(stockLbl);
        this.add(tasp);
        this.add(tablesp);
        
        this.add(lbl1);
        this.add(lbl2);
        this.add(lbl3);
        this.add(lbl4);
        this.add(lbl5);
        this.add(lbl6);
        this.add(lbl7);
        this.add(lbl8);
        
        this.add(panel);
        
        this.setVisible(false);
    }
    
    
    
    
    
    
    
}
