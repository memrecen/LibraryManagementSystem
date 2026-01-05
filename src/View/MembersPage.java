package View;

import java.awt.Color;
import java.awt.Font;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumnModel;

public class MembersPage extends JPanel{
    
    public JLabel lbl;
    public JLabel lbl1;
    public JLabel lbl2;
    public JLabel lbl3;
    public JLabel lbl4;
    public JLabel foundedMembersLBL;
    public JTextField searchTF;
    public JTextArea infoTA;
    
    public JComboBox eduStatusCB;
    
    public JTable membersT;
    public JScrollPane sp;
    
    public JRadioButton mRBTN;
    public JRadioButton fRBTN;
    public JRadioButton aRBTN;
    public ButtonGroup bg;
    
    public JButton searchbtn;
    public JButton refreshbtn;
    public JButton infobtn;
    public JButton editbtn;
    public JButton returnbtn;
    public JButton deletebtn;
    
    public DefaultTableModel model;
    
    public MembersPage(){
        
        this.setBounds(220, 0, 960, 760);
        this.setLayout(null);
        
        lbl = new JLabel("MEMBERS");
        lbl.setBounds(65, 45, 215, 47);
        lbl.setFont(new Font("Arial", Font.PLAIN, 40));
        lbl.setForeground(Color.BLUE);
        
        lbl1 = new JLabel("Gender:");
        lbl1.setBounds(620, 235, 80, 23);
        lbl1.setFont(new Font("Arial", Font.PLAIN, 20));
        
        lbl2 = new JLabel("Search member ID or name...");
        lbl2.setBounds(115, 152, 280, 23);
        lbl2.setFont(new Font("Arial", Font.PLAIN, 20));
        
        lbl3 = new JLabel("Number of members found:");
        lbl3.setBounds(115, 500, 265, 23);
        lbl3.setFont(new Font("Arial", Font.PLAIN, 20));
        
        lbl4 = new JLabel("Click for pay fine.");
        lbl4.setBounds(120, 668, 150, 23);
        lbl4.setFont(new Font("Arial", Font.PLAIN, 18));
        
        foundedMembersLBL = new JLabel("");
        foundedMembersLBL.setBounds(360, 500, 315, 23);
        foundedMembersLBL.setFont(new Font("Arial", Font.PLAIN, 20));
        
        searchTF = new JTextField("");
        searchTF.setBounds(115, 175, 400, 30);
        searchTF.setFont(new Font("Arial", Font.PLAIN, 18));
        
        infoTA = new JTextArea("!!!  - Please select the member you want to delete, edit, return or get information about.");
        infoTA.setBounds(675, 320, 179, 119);
        infoTA.setFont(new Font("Arial", Font.PLAIN, 20));
        infoTA.setLineWrap(true);
        infoTA.setWrapStyleWord(true);
        infoTA.setEditable(false);
        
        searchbtn = new JButton("Search");
        searchbtn.setBounds(515,175, 75, 30);
        searchbtn.setFont(new Font("Arial", Font.BOLD, 10));
        
        refreshbtn = new JButton("Refresh");
        refreshbtn.setBounds(620,175, 75, 30);
        refreshbtn.setFont(new Font("Arial", Font.BOLD, 10));
        
        infobtn = new JButton("Information");
        infobtn.setBounds(115,583, 150, 85);
        infobtn.setFont(new Font("Arial", Font.BOLD, 15));
        
        editbtn = new JButton("Edit");
        editbtn.setBounds(315,583, 150, 85);
        editbtn.setFont(new Font("Arial", Font.BOLD, 15));
        
        returnbtn = new JButton("Book Return");
        returnbtn.setBounds(515,583, 150, 85);
        returnbtn.setFont(new Font("Arial", Font.BOLD, 15));
        
        deletebtn = new JButton("Delete");
        deletebtn.setBounds(715,583, 150, 85);
        deletebtn.setFont(new Font("Arial", Font.BOLD, 15));
        
        model = new DefaultTableModel(new String[]{"Member ID", "Gender", "Member Name-Surname", "Edu. Status"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        membersT = new JTable(model);
        membersT.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        
        TableColumnModel columnModel = membersT.getColumnModel();
        
        columnModel.getColumn(0).setPreferredWidth(75);
        columnModel.getColumn(1).setPreferredWidth(50);
        columnModel.getColumn(2).setPreferredWidth(200);
        columnModel.getColumn(3).setPreferredWidth(150);
        
        membersT.getTableHeader().setResizingAllowed(false);
        membersT.getTableHeader().setReorderingAllowed(false);
        
        sp = new JScrollPane(membersT);
        sp.setBounds(115, 235, 475, 265);

        eduStatusCB = new JComboBox<>(new String[]{"","Secondary School","High School","University","Not a Student"});
        eduStatusCB.setBounds(725, 175, 120, 30);
        
        mRBTN = new JRadioButton("Male");
        mRBTN.setBounds(745, 235, 65, 23);
        mRBTN.setFont(new Font("Arial", Font.PLAIN, 18));
        
        fRBTN = new JRadioButton("Female");
        fRBTN.setBounds(810, 235, 100, 23);
        fRBTN.setFont(new Font("Arial", Font.PLAIN, 18));
        
        aRBTN = new JRadioButton("All",true);
        aRBTN.setBounds(700, 235, 45, 23);
        aRBTN.setFont(new Font("Arial", Font.PLAIN, 18));
        
        bg = new ButtonGroup();
        bg.add(mRBTN);
        bg.add(fRBTN);
        bg.add(aRBTN);
        
        
        
        this.add(lbl);
        this.add(lbl1);
        this.add(lbl2);
        this.add(lbl3);
        this.add(lbl4);
        this.add(mRBTN);
        this.add(fRBTN);
        this.add(aRBTN);
        this.add(searchTF);
        this.add(infoTA);
        this.add(searchbtn);
        this.add(refreshbtn);
        this.add(infobtn);
        this.add(editbtn);
        this.add(returnbtn);
        this.add(deletebtn);
        this.add(sp);
        this.add(eduStatusCB);
        this.add(foundedMembersLBL);
        
        
        this.setVisible(false);
    }
    
    
    
    
    
    
    
}
