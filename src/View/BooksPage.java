package View;

import java.awt.Color;
import java.awt.Font;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumnModel;

public class BooksPage extends JPanel{
    
    public JLabel lbl;
    public JLabel lbl2;
    public JLabel lbl3;
    public JTextField searchTF;
    public JLabel foundedBookLBL;
    public JTextArea infoTA;
    
    public JComboBox genreCB;
    
    public JTable booksT;
    public JScrollPane sp;
    public DefaultTableModel model;
    
    public JButton searchbtn;
    public JButton refreshbtn;
    public JButton infobtn;
    public JButton editbtn;
    public JButton rentbtn;
    public JButton deletebtn;
    
    public JRadioButton allRBTN;
    public JRadioButton insRBTN;
    public JRadioButton outsRBTN;
    public ButtonGroup bg;
    
    public BooksPage(){
        
        this.setBounds(220, 0, 960, 760);
        this.setLayout(null);
        
        lbl = new JLabel("BOOKS");
        lbl.setBounds(65, 45, 215, 47);
        lbl.setFont(new Font("Arial", Font.PLAIN, 40));
        lbl.setForeground(Color.BLUE);
        
        lbl2 = new JLabel("Search book ID, title or author...");
        lbl2.setBounds(115, 152, 310, 23);
        lbl2.setFont(new Font("Arial", Font.PLAIN, 20));
        
        lbl3 = new JLabel("Number of books found:");
        lbl3.setBounds(115, 500, 260, 23);
        lbl3.setFont(new Font("Arial", Font.PLAIN, 20));
        
        foundedBookLBL = new JLabel("0");
        foundedBookLBL.setBounds(330, 500, 315, 23);
        foundedBookLBL.setFont(new Font("Arial", Font.PLAIN, 20));
        
        searchTF = new JTextField("");
        searchTF.setBounds(115, 175, 400, 30);
        searchTF.setFont(new Font("Arial", Font.PLAIN, 18));
        
        infoTA = new JTextArea("!!!  - Please select the book you want to delete, edit, rent or get information about.");
        infoTA.setBounds(725, 320, 179, 119);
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
        
        rentbtn = new JButton("Book Rent");
        rentbtn.setBounds(515,583, 150, 85);
        rentbtn.setFont(new Font("Arial", Font.BOLD, 15));
        
        deletebtn = new JButton("Delete");
        deletebtn.setBounds(715,583, 150, 85);
        deletebtn.setFont(new Font("Arial", Font.BOLD, 15));
        
        model = new DefaultTableModel(new String[]{"Book ID","Book Title", "Book Author", "Book Genre"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        booksT = new JTable(model);
        booksT.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        
        TableColumnModel columnModel = booksT.getColumnModel();
        
        columnModel.getColumn(0).setPreferredWidth(50);
        columnModel.getColumn(1).setPreferredWidth(200);
        columnModel.getColumn(2).setPreferredWidth(180);
        columnModel.getColumn(3).setPreferredWidth(150);
        
        booksT.getTableHeader().setResizingAllowed(false);
        booksT.getTableHeader().setReorderingAllowed(false);
        
        sp = new JScrollPane(booksT);
        sp.setBounds(115, 235, 580, 265);
        
        genreCB = new JComboBox<>(new String[]{"","Memoir book","Research-Review book","Science book","Biography book","Comic book","Book of essays","Literature book",
            "Educational book","Philosophy book","The book of youth","Travel book","Storybook","Hobby book","Review book","Business Economics-Law book",
            "Personal Development book","The fairy tale book","The humor book","The story book","The crime book","Psychology book","The novel book","Health book",
            "Art - Design book","Art- Music book","The book of Cinema History","Interview book","Poetry book","History book","Cookbooks"});
        genreCB.setBounds(725, 175, 175, 30);
        
        allRBTN = new JRadioButton("All",true);
        allRBTN.setBounds(725, 235, 45, 23);
        allRBTN.setFont(new Font("Arial", Font.PLAIN, 18));
        
        insRBTN = new JRadioButton("In stock");
        insRBTN.setBounds(780, 235, 100, 23);
        insRBTN.setFont(new Font("Arial", Font.PLAIN, 18));
        
        outsRBTN = new JRadioButton("Out of stock");
        outsRBTN.setBounds(780, 260, 130, 23);
        outsRBTN.setFont(new Font("Arial", Font.PLAIN, 18));
        
        bg = new ButtonGroup();
        
        bg.add(outsRBTN);
        bg.add(insRBTN);
        bg.add(allRBTN);
        
        
        
        
        this.add(lbl);
        this.add(lbl2);
        this.add(lbl3);
        this.add(searchTF);
        this.add(foundedBookLBL);
        this.add(infoTA);
        this.add(searchbtn);
        this.add(refreshbtn);
        this.add(infobtn);
        this.add(editbtn);
        this.add(rentbtn);
        this.add(deletebtn);
        this.add(sp);
        this.add(genreCB);
        this.add(insRBTN);
        this.add(outsRBTN);
        this.add(allRBTN);
        
        this.setVisible(false);
    }
    
    
    
    
    
    
    
    
}
