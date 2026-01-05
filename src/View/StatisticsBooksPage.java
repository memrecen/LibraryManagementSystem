package View;

import java.awt.Color;
import java.awt.Font;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumnModel;

public class StatisticsBooksPage extends JPanel{
    
    public JLabel lbl1;
    public JLabel lbl2;
    public JLabel totalLBL;
    
    public JTextField searchTF;
    
    public JButton searchBTN;
    public JButton refreshBTN;
    
    public JComboBox genreCB;
    
    public JCheckBox delayCHB;
    
    public JTable table;
    public JScrollPane sp;
    public DefaultTableModel model;
    
    public StatisticsBooksPage(){
        this.setBounds(0, 160, 960, 600);
        this.setLayout(null);
        this.setBackground(Color.WHITE);
        
        lbl1 = new JLabel("Book ID, title or author...");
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
        
        genreCB = new JComboBox<>(new String[]{"","Memoir book","Research-Review book","Science book","Biography book","Comic book","Book of essays","Literature book",
            "Educational book","Philosophy book","The book of youth","Travel book","Storybook","Hobby book","Review book","Business Economics-Law book",
            "Personal Development book","The fairy tale book","The humor book","The story book","The crime book","Psychology book","The novel book","Health book",
            "Art - Design book","Art- Music book","The book of Cinema History","Interview book","Poetry book","History book","Cookbooks"});
        genreCB.setBounds(710, 70, 180, 30);
        
        delayCHB = new JCheckBox("Delayed return");
        delayCHB.setBounds(710, 47, 180, 23);
        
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
        this.add(genreCB);
        this.add(delayCHB);
        
        this.setVisible(false);
    }
    
    
}
