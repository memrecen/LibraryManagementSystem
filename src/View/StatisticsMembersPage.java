package View;

import java.awt.Color;
import java.awt.Font;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumnModel;

public class StatisticsMembersPage extends JPanel{
    
    public JLabel lbl1;
    public JLabel lbl2;
    public JLabel totalLBL;
    
    public JTextField searchTF;
    
    public JButton searchBTN;
    public JButton refreshBTN;
    
    public JComboBox eduStatusCB;
    
    public JRadioButton mRBTN;
    public JRadioButton fRBTN;
    public JRadioButton aRBTN;
    public ButtonGroup bg;
    
    public JTable table;
    public JScrollPane sp;
    public DefaultTableModel model;
    
    public StatisticsMembersPage(){
        this.setBounds(0, 160, 960, 600);
        this.setLayout(null);
        this.setBackground(Color.WHITE);
        
        lbl1 = new JLabel("Member ID or name...");
        lbl1.setBounds(80, 47, 240, 23);
        lbl1.setFont(new Font("Arial", Font.PLAIN, 20));
        
        lbl2 = new JLabel("Total:");
        lbl2.setBounds(80, 535, 60, 23);
        lbl2.setFont(new Font("Arial", Font.PLAIN, 20));
        
        totalLBL = new JLabel("");
        totalLBL.setBounds(140, 535, 100, 23);
        totalLBL.setFont(new Font("Arial", Font.PLAIN, 20));
        
        searchTF = new JTextField("");
        searchTF.setBounds(80, 70, 400, 30);
        searchTF.setFont(new Font("Arial", Font.PLAIN, 18));
        
        searchBTN = new JButton("Search");
        searchBTN.setBounds(480,70, 90, 30);
        searchBTN.setFont(new Font("Arial", Font.BOLD, 10));
        
        refreshBTN = new JButton("Refresh");
        refreshBTN.setBounds(580,70, 90, 30);
        refreshBTN.setFont(new Font("Arial", Font.BOLD, 10));
        
        eduStatusCB = new JComboBox<>(new String[]{"","Secondary School","High School","University","Not a Student"});
        eduStatusCB.setBounds(710, 70, 180, 30);
        
        mRBTN = new JRadioButton("Male");
        mRBTN.setBounds(755, 47, 65, 23);
        mRBTN.setFont(new Font("Arial", Font.PLAIN, 18));
        
        fRBTN = new JRadioButton("Female");
        fRBTN.setBounds(820, 47, 100, 23);
        fRBTN.setFont(new Font("Arial", Font.PLAIN, 18));
        
        aRBTN = new JRadioButton("All",true);
        aRBTN.setBounds(710, 47, 45, 23);
        aRBTN.setFont(new Font("Arial", Font.PLAIN, 18));
        
        bg = new ButtonGroup();
        bg.add(mRBTN);
        bg.add(fRBTN);
        bg.add(aRBTN);
        
        model = new DefaultTableModel(new String[]{"M.ID","Gender","Name Surname","Edu. Status","B.ID","Book Title", "Book Author", "Book Genre","Rent Date","Return Date"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        table = new JTable(model);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        
        TableColumnModel columnModel = table.getColumnModel();
        
        columnModel.getColumn(0).setPreferredWidth(40);
        columnModel.getColumn(1).setPreferredWidth(50);
        columnModel.getColumn(2).setPreferredWidth(160);
        columnModel.getColumn(3).setPreferredWidth(80);
        columnModel.getColumn(4).setPreferredWidth(40);
        columnModel.getColumn(5).setPreferredWidth(150);
        columnModel.getColumn(6).setPreferredWidth(120);
        columnModel.getColumn(7).setPreferredWidth(120);
        columnModel.getColumn(8).setPreferredWidth(70);
        columnModel.getColumn(9).setPreferredWidth(70);
        
        table.getTableHeader().setResizingAllowed(false);
        table.getTableHeader().setReorderingAllowed(false);
        
        sp = new JScrollPane(table);
        sp.setBounds(30, 125, 900, 410);
        
        
        this.add(totalLBL);
        this.add(lbl1);
        this.add(lbl2);
        this.add(searchTF);
        this.add(searchBTN);
        this.add(refreshBTN);
        this.add(sp);
        this.add(eduStatusCB);
        this.add(mRBTN);
        this.add(fRBTN);
        this.add(aRBTN);
        
        this.setVisible(false);
    }
    
    
    
}
