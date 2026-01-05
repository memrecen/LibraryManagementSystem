package Main;

import Controller.BooksController;
import Controller.MembersController;
import Controller.RentedBooksController;
import Controller.ReturnedBooksController;
import Controller.UsersController;
import Model.Books;
import Model.Members;
import Model.RentedBooks;
import Model.ReturnedBooks;
import Model.Users;

import View.AddBookPage;
import View.AddMemberPage;
import View.BEditFrame;
import View.BInfoFrame;
import View.BRentFrame;
import View.BooksPage;
import View.LoginPage;
import View.MEditFrame;
import View.MInfoFrame;
import View.MReturnFrame;
import View.MainPage;
import View.MembersPage;
import View.PChangePwFrame;
import View.PUpdateFrame;
import View.ProfilePage;
import View.RegisterPage;
import View.StatisticsBooksPage;
import View.StatisticsMembersPage;
import View.StatisticsMostPage;
import View.StatisticsPage;

import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.Collections;
import javax.swing.*;

public class Main {
    
    public static void main(String[] args) {
        
        JFrame f = new JFrame("Library");
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setSize(1200, 800);
        f.setLayout(null);
        f.setResizable(false);
        
        LoginPage loginPage = new LoginPage();
        RegisterPage registerPage = new RegisterPage();
        MainPage mainPage = new MainPage();
        ProfilePage profilePage = new ProfilePage();
        AddBookPage addBookPage = new AddBookPage(); 
        BooksPage booksPage = new BooksPage();
        AddMemberPage addMemberPage = new AddMemberPage();
        MembersPage membersPage = new MembersPage();
        StatisticsPage statisticsPage = new StatisticsPage();
        
        StatisticsBooksPage statisticsBooksPage = new StatisticsBooksPage();
        StatisticsMembersPage statisticsMembersPage = new StatisticsMembersPage();
        StatisticsMostPage statisticsMostPage = new StatisticsMostPage();
        
        PUpdateFrame pUpdateFrame = new PUpdateFrame();
        PChangePwFrame pChangePwFrame = new PChangePwFrame();
        BInfoFrame bInfoFrame = new BInfoFrame();
        BEditFrame bEditFrame = new BEditFrame();
        BRentFrame bRentFrame = new BRentFrame();
        MInfoFrame mInfoFrame = new MInfoFrame();
        MEditFrame mEditFrame = new MEditFrame();
        MReturnFrame mReturnFrame = new MReturnFrame();
        
        statisticsPage.add(statisticsBooksPage);
        statisticsPage.add(statisticsMembersPage);
        statisticsPage.add(statisticsMostPage);
        
        mainPage.add(profilePage);
        mainPage.add(addBookPage);
        mainPage.add(booksPage);
        mainPage.add(addMemberPage);
        mainPage.add(membersPage);
        mainPage.add(statisticsPage);
        
        UsersController.createUsersTable();
        BooksController.createBooksTable();
        MembersController.createMembersTable();
        RentedBooksController.createRentedBooksTable();
        ReturnedBooksController.createReturnedBooksTable();
        
        
        loginPage.loginbtn.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                String password = new String(loginPage.passwordPF.getPassword());
                String userName = loginPage.userNmaeTF.getText();
                
                if(loginPage.userNmaeTF.getText().equals("") || password.equals("")){
                    JOptionPane.showMessageDialog(f, "Please fill in all fields!", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                if(UsersController.getUserByUserName(userName)!=null){
                    if(UsersController.getUserByUserName(userName).getPassword().equals(password)){
                        loginPage.setVisible(false);
                        registerPage.setVisible(false);
                        mainPage.setVisible(true);
                        profilePage.setVisible(true);
                        addBookPage.setVisible(false);
                        booksPage.setVisible(false);
                        addMemberPage.setVisible(false);
                        membersPage.setVisible(false);
                        statisticsPage.setVisible(false);
                        
                        Users.thisuser = userName;
                        
                        loginPage.userNmaeTF.setText("");
                        loginPage.passwordPF.setText("");
                        
                        profilePage.namelbl.setText(UsersController.getUserByUserName(userName).getName());
                        profilePage.surnamelbl.setText(UsersController.getUserByUserName(userName).getSurname());
                        profilePage.tclbl.setText(UsersController.getUserByUserName(userName).getTc());
                        profilePage.birthlbl.setText(UsersController.getUserByUserName(userName).getDob());
                        profilePage.userNamelbl.setText(UsersController.getUserByUserName(userName).getUserName());
                        profilePage.emaillbl.setText(UsersController.getUserByUserName(userName).getEmail());
                    }else{
                        JOptionPane.showMessageDialog(f, "The username or password is incorrect!", "Error", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                }else{
                    JOptionPane.showMessageDialog(f, "The username or password is incorrect!", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
            }
        });
        
        loginPage.registerbtn.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                loginPage.setVisible(false);
                registerPage.setVisible(true);
                mainPage.setVisible(false);
                profilePage.setVisible(false);
                addBookPage.setVisible(false);
                booksPage.setVisible(false);
                addMemberPage.setVisible(false);
                membersPage.setVisible(false);
                statisticsPage.setVisible(false);
                
                loginPage.userNmaeTF.setText("");
                loginPage.passwordPF.setText("");
            }
        });
        
        registerPage.registerBTN.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                
                String name = registerPage.nameTF.getText();
                String surname = registerPage.surnameTF.getText();
                int day = (Integer) registerPage.dayJS.getValue();
                int month = (Integer) registerPage.monthJS.getValue();
                int year = (Integer) registerPage.yearJS.getValue();
                String dob = day + "/" + month + "/" + year; 
                String tc = registerPage.tcTF.getText();
                String email = registerPage.gmailTF.getText();
                String username = registerPage.userNameTF.getText();
                String password = registerPage.passwordTF.getText();

                if (name.isEmpty() || surname.isEmpty() || tc.isEmpty() || email.isEmpty() || username.isEmpty() || password.isEmpty()) {
                    JOptionPane.showMessageDialog(f, "Please fill in all fields!", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                try {
                    Double.parseDouble(tc);
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(f, "Enter a valid TC ID number!", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                if (tc.length() != 11) {
                    JOptionPane.showMessageDialog(f, "The TC ID Number must be 11 digits!", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                for (Users user : UsersController.getAllUsers()) {
                    if(user.getTc().equals(tc)){
                        JOptionPane.showMessageDialog(f, "This TC ID number is already being used!", "Error", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                }
                
                for (Users user : UsersController.getAllUsers()) {
                    if(user.getUserName().equals(username)){
                        JOptionPane.showMessageDialog(f, "This username is already being used!", "Error", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                }
                
                UsersController.addUser(username, password, name, surname, dob, tc, email);
                
                JOptionPane.showMessageDialog(f, "Registration is successful!", "Information", JOptionPane.INFORMATION_MESSAGE);
                
                loginPage.setVisible(true);
                registerPage.setVisible(false);
                mainPage.setVisible(false);
                profilePage.setVisible(true);
                addBookPage.setVisible(false);
                booksPage.setVisible(false);
                addMemberPage.setVisible(false);
                membersPage.setVisible(false);
                statisticsPage.setVisible(false);
                
                registerPage.nameTF.setText("");
                registerPage.surnameTF.setText("");
                registerPage.dayJS.setValue(31);
                registerPage.monthJS.setValue(12);
                registerPage.yearJS.setValue(2024);
                registerPage.tcTF.setText("");
                registerPage.gmailTF.setText("");
                registerPage.userNameTF.setText("");
                registerPage.passwordTF.setText("");
                
            }
        });
        
        registerPage.backBTN.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                
                loginPage.setVisible(true);
                registerPage.setVisible(false);
                mainPage.setVisible(false);
                profilePage.setVisible(true);
                addBookPage.setVisible(false);
                booksPage.setVisible(false);
                addMemberPage.setVisible(false);
                membersPage.setVisible(false);
                statisticsPage.setVisible(false);
                
            }
            
        });
        
        mainPage.profilbtn.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                loginPage.setVisible(false);
                registerPage.setVisible(false);
                mainPage.setVisible(true);
                profilePage.setVisible(true);
                addBookPage.setVisible(false);
                booksPage.setVisible(false);
                addMemberPage.setVisible(false);
                membersPage.setVisible(false);
                statisticsPage.setVisible(false);
                
                mainPage.profilbtn.setBackground(Color.LIGHT_GRAY);
                mainPage.addbookbtn.setBackground(Color.WHITE);
                mainPage.booksbtn.setBackground(Color.WHITE);
                mainPage.adduserbtn.setBackground(Color.WHITE);
                mainPage.usersbtn.setBackground(Color.WHITE);
                mainPage.statisticsbtn.setBackground(Color.WHITE);
                
            }
        });
        
        mainPage.addbookbtn.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                loginPage.setVisible(false);
                registerPage.setVisible(false);
                mainPage.setVisible(true);
                profilePage.setVisible(false);
                addBookPage.setVisible(true);
                booksPage.setVisible(false);
                addMemberPage.setVisible(false);
                membersPage.setVisible(false);
                statisticsPage.setVisible(false);
                
                mainPage.profilbtn.setBackground(Color.WHITE);
                mainPage.addbookbtn.setBackground(Color.LIGHT_GRAY);
                mainPage.booksbtn.setBackground(Color.WHITE);
                mainPage.adduserbtn.setBackground(Color.WHITE);
                mainPage.usersbtn.setBackground(Color.WHITE);
                mainPage.statisticsbtn.setBackground(Color.WHITE);
                
            }
        });
        
        mainPage.booksbtn.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                loginPage.setVisible(false);
                registerPage.setVisible(false);
                mainPage.setVisible(true);
                profilePage.setVisible(false);
                addBookPage.setVisible(false);
                booksPage.setVisible(true);
                addMemberPage.setVisible(false);
                membersPage.setVisible(false);
                statisticsPage.setVisible(false);
                
                mainPage.profilbtn.setBackground(Color.WHITE);
                mainPage.addbookbtn.setBackground(Color.WHITE);
                mainPage.booksbtn.setBackground(Color.LIGHT_GRAY);
                mainPage.adduserbtn.setBackground(Color.WHITE);
                mainPage.usersbtn.setBackground(Color.WHITE);
                mainPage.statisticsbtn.setBackground(Color.WHITE);
                
                booksPage.model.setRowCount(0);
                for (Books book : BooksController.getAllBooks()) {
                    booksPage.model.addRow(new Object[]{book.getId(),book.getTitle(),book.getAuthor(),book.getGenre()});
                }
                booksPage.foundedBookLBL.setText(""+booksPage.model.getRowCount());
                
            }
        });
        
        mainPage.adduserbtn.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                loginPage.setVisible(false);
                registerPage.setVisible(false);
                mainPage.setVisible(true);
                profilePage.setVisible(false);
                addBookPage.setVisible(false);
                booksPage.setVisible(false);
                addMemberPage.setVisible(true);
                membersPage.setVisible(false);
                statisticsPage.setVisible(false);
                
                mainPage.profilbtn.setBackground(Color.WHITE);
                mainPage.addbookbtn.setBackground(Color.WHITE);
                mainPage.booksbtn.setBackground(Color.WHITE);
                mainPage.adduserbtn.setBackground(Color.LIGHT_GRAY);
                mainPage.usersbtn.setBackground(Color.WHITE);
                mainPage.statisticsbtn.setBackground(Color.WHITE);
                
            }
        });
        
        mainPage.usersbtn.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                loginPage.setVisible(false);
                registerPage.setVisible(false);
                mainPage.setVisible(true);
                profilePage.setVisible(false);
                addBookPage.setVisible(false);
                booksPage.setVisible(false);
                addMemberPage.setVisible(false);
                membersPage.setVisible(true);
                statisticsPage.setVisible(false);
                
                mainPage.profilbtn.setBackground(Color.WHITE);
                mainPage.addbookbtn.setBackground(Color.WHITE);
                mainPage.booksbtn.setBackground(Color.WHITE);
                mainPage.adduserbtn.setBackground(Color.WHITE);
                mainPage.usersbtn.setBackground(Color.LIGHT_GRAY);
                mainPage.statisticsbtn.setBackground(Color.WHITE);
                
                membersPage.model.setRowCount(0);
                for (Members member : MembersController.getAllMembers()) {
                    membersPage.model.addRow(new Object[]{member.getId(),member.getGender(),member.getName()+" "+member.getSurname(),member.getEduStatus()});
                }
                membersPage.foundedMembersLBL.setText(""+membersPage.model.getRowCount());
            }
        });
        
        mainPage.statisticsbtn.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                loginPage.setVisible(false);
                registerPage.setVisible(false);
                mainPage.setVisible(true);
                profilePage.setVisible(false);
                addBookPage.setVisible(false);
                booksPage.setVisible(false);
                addMemberPage.setVisible(false);
                membersPage.setVisible(false);
                statisticsPage.setVisible(true);
                
                mainPage.profilbtn.setBackground(Color.WHITE);
                mainPage.addbookbtn.setBackground(Color.WHITE);
                mainPage.booksbtn.setBackground(Color.WHITE);
                mainPage.adduserbtn.setBackground(Color.WHITE);
                mainPage.usersbtn.setBackground(Color.WHITE);
                mainPage.statisticsbtn.setBackground(Color.LIGHT_GRAY);
                
                int mid = ReturnedBooksController.findMostMember(ReturnedBooksController.getAllBooks());
                int bid = ReturnedBooksController.findMostBook(ReturnedBooksController.getAllBooks());
                int ssbid = ReturnedBooksController.findMostSecondaryBook(ReturnedBooksController.getAllBooks());
                int hsbid = ReturnedBooksController.findMostHighSchoolBook(ReturnedBooksController.getAllBooks());
                int usbid = ReturnedBooksController.findMostUniversityBook(ReturnedBooksController.getAllBooks());
                int nsbid = ReturnedBooksController.findMostNotStudentBook(ReturnedBooksController.getAllBooks());
                
                Members member = MembersController.getMemberById(mid);
                String gender = member.getGender();
                String nm = member.getName()+" "+member.getSurname();
                String eduStatu = member.getEduStatus();
                
                Books book = BooksController.getBookById(bid);
                String title = book.getTitle();
                String author = book.getAuthor();
                String genre = book.getGenre();
                
                Books book1 = BooksController.getBookById(ssbid);
                String title1 = book1.getTitle();
                String author1 = book1.getAuthor();
                String genre1 = book1.getGenre();
                
                Books book2 = BooksController.getBookById(hsbid);
                String title2 = book2.getTitle();
                String author2 = book2.getAuthor();
                String genre2 = book2.getGenre();
                
                Books book3 = BooksController.getBookById(usbid);
                String title3 = book3.getTitle();
                String author3 = book3.getAuthor();
                String genre3 = book3.getGenre();
                
                Books book4 = BooksController.getBookById(nsbid);
                String title4 = book4.getTitle();
                String author4 = book4.getAuthor();
                String genre4 = book4.getGenre();
                
                statisticsMostPage.memberTF.setText(mid+" - "+gender+" - "+nm+" - "+eduStatu);
                statisticsMostPage.bookTF.setText(bid+" - "+title+" - "+author+" - "+genre);
                statisticsMostPage.ssTF.setText(ssbid+" - "+title1+" - "+author1+" - "+genre1);
                statisticsMostPage.hsTF.setText(hsbid+" - "+title2+" - "+author2+" - "+genre2);
                statisticsMostPage.usTF.setText(usbid+" - "+title3+" - "+author3+" - "+genre3);
                statisticsMostPage.nsTF.setText(nsbid+" - "+title4+" - "+author4+" - "+genre4);
                
            }
        });
        
        profilePage.logOutbtn.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                loginPage.setVisible(true);
                registerPage.setVisible(false);
                mainPage.setVisible(false);
                profilePage.setVisible(false);
                addBookPage.setVisible(false);
                booksPage.setVisible(false);
                addMemberPage.setVisible(false);
                membersPage.setVisible(false);
                statisticsPage.setVisible(false);
            }
        });
        
        profilePage.updatebtn.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                pUpdateFrame.newUserNameTF.setText(profilePage.userNamelbl.getText());
                pUpdateFrame.newEmailTF.setText(profilePage.emaillbl.getText());
                pUpdateFrame.setVisible(true);
            }
        });
        
        profilePage.changepassbtn.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                pChangePwFrame.setVisible(true);
            }
        });
        
        pUpdateFrame.updatebtn.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                String oldUserName = profilePage.userNamelbl.getText();
                String newUserName = pUpdateFrame.newUserNameTF.getText();
                
                for (Users user : UsersController.getAllUsers()) {
                    if(user.getUserName().equals(newUserName)){
                        JOptionPane.showMessageDialog(f, "This username is already being used!", "Error", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                }
                
                if(!pUpdateFrame.newUserNameTF.getText().equals("")){
                    UsersController.updateUserName(oldUserName, newUserName);
                    profilePage.userNamelbl.setText(newUserName);
                }
                if(!pUpdateFrame.newEmailTF.getText().equals("")){
                    UsersController.updateEmail(oldUserName, pUpdateFrame.newEmailTF.getText());
                    profilePage.emaillbl.setText(pUpdateFrame.newEmailTF.getText());
                }
                
                if(!pUpdateFrame.newUserNameTF.getText().equals("") || !pUpdateFrame.newEmailTF.getText().equals("")){
                    JOptionPane.showMessageDialog(pUpdateFrame, "Informations has been updated!", "Information", JOptionPane.INFORMATION_MESSAGE);
                }
                
                pUpdateFrame.setVisible(false);
                
                pUpdateFrame.newUserNameTF.setText("");
                pUpdateFrame.newEmailTF.setText("");
            }
        });
        
        pChangePwFrame.changebtn.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                String userName = profilePage.userNamelbl.getText();
                
                if(!pChangePwFrame.oldPwTF.getText().equals("") && !pChangePwFrame.newPwTF.getText().equals("") && !pChangePwFrame.againNewPwTF.getText().equals("")){
                    if(pChangePwFrame.oldPwTF.getText().equals(UsersController.getUserByUserName(userName).getPassword())){
                        if(pChangePwFrame.newPwTF.getText().equals(pChangePwFrame.againNewPwTF.getText())){
                            
                            UsersController.changePassword(userName, pChangePwFrame.newPwTF.getText());
                            
                            JOptionPane.showMessageDialog(pChangePwFrame, "The password has been changed!", "Information", JOptionPane.INFORMATION_MESSAGE);
                            
                            pChangePwFrame.setVisible(false);
                
                            pChangePwFrame.oldPwTF.setText("");
                            pChangePwFrame.newPwTF.setText("");
                            pChangePwFrame.againNewPwTF.setText("");
                            
                        }else{
                            JOptionPane.showMessageDialog(pChangePwFrame, "The new passwords are not the same!", "Error", JOptionPane.ERROR_MESSAGE);
                        }
                    }else{
                        JOptionPane.showMessageDialog(pChangePwFrame, "Your old password is not correct!", "Error", JOptionPane.ERROR_MESSAGE);
                    }
                }else{
                    JOptionPane.showMessageDialog(pChangePwFrame, "Please fill in all fields!", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        
        profilePage.removeaccbtn.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                String userName = profilePage.userNamelbl.getText();
                
                int n = JOptionPane.showConfirmDialog(f, "Do you want to remove your account ?", "Confirm",
                        JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
                
                if(n == JOptionPane.YES_OPTION){
                    
                    UsersController.removeAccount(userName);
                    
                    loginPage.setVisible(true);
                    registerPage.setVisible(false);
                    mainPage.setVisible(false);
                    profilePage.setVisible(false);
                    addBookPage.setVisible(false);
                    booksPage.setVisible(false);
                    addMemberPage.setVisible(false);
                    membersPage.setVisible(false);
                    statisticsPage.setVisible(false);
                }
                
            }
        });
        
        addBookPage.addbtn.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                
                try {
                    Integer.parseInt(addBookPage.releaseYearTF.getText());
                    Integer.parseInt(addBookPage.numberOfPagesTF.getText());
                    Integer.parseInt(addBookPage.stockTF.getText());
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(f, "Please enter the correct values!", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                String title = addBookPage.bnameTF.getText();
                String author = addBookPage.bauthorTF.getText();
                String releaseYear = addBookPage.releaseYearTF.getText();
                String genre = (String) addBookPage.bGenreCB.getSelectedItem();
                String numberOfPage = addBookPage.numberOfPagesTF.getText();
                int stock = Integer.parseInt(addBookPage.stockTF.getText());
                String preface = addBookPage.prefaceTA.getText();
                
                int year = Integer.parseInt(addBookPage.releaseYearTF.getText());
                
                if (year > 2024) {
                    JOptionPane.showMessageDialog(f, "Please enter a valid release year!", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                if(title.equals("") || author.equals("") || releaseYear.equals("") || numberOfPage.equals("") || 
                        addBookPage.stockTF.getText().equals("")){
                    JOptionPane.showMessageDialog(f, "Please fill in all fields!", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }else{
                    
                    BooksController.addBook(title, author, releaseYear, genre, numberOfPage, stock, preface);
                    
                    int bid=0;
                    
                    for (Books book : BooksController.getAllBooks()) {
                        if(book.getTitle().equals(title) && book.getAuthor().equals(author)){
                            bid = book.getId();
                        }
                    }
                    
                    JOptionPane.showMessageDialog(f, "The book has been added!", "Information", JOptionPane.INFORMATION_MESSAGE);
                    
                    addBookPage.bnameTF.setText("");
                    addBookPage.bauthorTF.setText("");
                    addBookPage.releaseYearTF.setText("");
                    addBookPage.bGenreCB.setSelectedIndex(0);
                    addBookPage.numberOfPagesTF.setText("");
                    addBookPage.stockTF.setText("");
                    addBookPage.prefaceTA.setText("");
                    
                }
                
            }
        });
        
        booksPage.refreshbtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                
                booksPage.searchTF.setText("");
                booksPage.genreCB.setSelectedIndex(0);
                booksPage.model.setRowCount(0);
                booksPage.allRBTN.setSelected(true);
                booksPage.insRBTN.setSelected(false);
                booksPage.outsRBTN.setSelected(false);
                
                for (Books book : BooksController.getAllBooks()) {
                    booksPage.model.addRow(new Object[]{book.getId(),book.getTitle(),book.getAuthor(),book.getGenre()});
                }
                booksPage.foundedBookLBL.setText(""+booksPage.model.getRowCount());
                
            }
        });
        
        booksPage.searchbtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                
                String selected = (String) booksPage.genreCB.getSelectedItem();
                String search = booksPage.searchTF.getText();
                String selectedbg = "";
                
                for (AbstractButton button : Collections.list(booksPage.bg.getElements())) {
                    if (button.isSelected()) {
                        selectedbg = button.getText();
                        break;
                    }
                }
                
                booksPage.model.setRowCount(0);
                
                if(!selected.equalsIgnoreCase("")){
                    if(!search.equalsIgnoreCase("")){
                        if(selectedbg.equalsIgnoreCase("All")){
                            for (Books book : BooksController.getAllBooks()) {
                                String id = Integer.toString(book.getId());
                                String title = book.getTitle();
                                String author = book.getAuthor();
                                String genre = book.getGenre();
                                if((search.equals(id) || search.equalsIgnoreCase(title) || search.equalsIgnoreCase(author)) && selected.equalsIgnoreCase(genre)){
                                    booksPage.model.addRow(new Object[]{id,title,author,genre});
                                }
                            }
                            booksPage.foundedBookLBL.setText(""+booksPage.model.getRowCount());
                        }else if(selectedbg.equalsIgnoreCase("In stock")){
                            for (Books book : BooksController.getAllBooks()) {
                                String id = Integer.toString(book.getId());
                                String title = book.getTitle();
                                String author = book.getAuthor();
                                String genre = book.getGenre();
                                if((search.equals(id) || search.equalsIgnoreCase(title) || search.equalsIgnoreCase(author)) && selected.equalsIgnoreCase(genre) && (book.getStock()!=0)){
                                    booksPage.model.addRow(new Object[]{id,title,author,genre});
                                }
                            }
                            booksPage.foundedBookLBL.setText(""+booksPage.model.getRowCount());
                        }else if(selectedbg.equalsIgnoreCase("Out of stock")){
                            for (Books book : BooksController.getAllBooks()) {
                                String id = Integer.toString(book.getId());
                                String title = book.getTitle();
                                String author = book.getAuthor();
                                String genre = book.getGenre();
                                if((search.equals(id) || search.equalsIgnoreCase(title) || search.equalsIgnoreCase(author)) && selected.equalsIgnoreCase(genre) && (book.getStock()==0)){
                                    booksPage.model.addRow(new Object[]{id,title,author,genre});
                                }
                            }
                            booksPage.foundedBookLBL.setText(""+booksPage.model.getRowCount());
                        }
                    }else{
                        if(selectedbg.equalsIgnoreCase("All")){
                            for (Books book : BooksController.getAllBooks()) {
                                String id = Integer.toString(book.getId());
                                String title = book.getTitle();
                                String author = book.getAuthor();
                                String genre = book.getGenre();
                                if(selected.equalsIgnoreCase(genre)){
                                    booksPage.model.addRow(new Object[]{id,title,author,genre});
                                }
                            }
                            booksPage.foundedBookLBL.setText(""+booksPage.model.getRowCount());
                        }else if(selectedbg.equalsIgnoreCase("In stock")){
                            for (Books book : BooksController.getAllBooks()) {
                                String id = Integer.toString(book.getId());
                                String title = book.getTitle();
                                String author = book.getAuthor();
                                String genre = book.getGenre();
                                if(selected.equalsIgnoreCase(genre) && (book.getStock()!=0)){
                                    booksPage.model.addRow(new Object[]{id,title,author,genre});
                                }
                            }
                            booksPage.foundedBookLBL.setText(""+booksPage.model.getRowCount());
                        }else if(selectedbg.equalsIgnoreCase("Out of stock")){
                            for (Books book : BooksController.getAllBooks()) {
                                String id = Integer.toString(book.getId());
                                String title = book.getTitle();
                                String author = book.getAuthor();
                                String genre = book.getGenre();
                                if(selected.equalsIgnoreCase(genre) && (book.getStock()==0)){
                                    booksPage.model.addRow(new Object[]{id,title,author,genre});
                                }
                            }
                            booksPage.foundedBookLBL.setText(""+booksPage.model.getRowCount());
                        }
                    }
                }else{
                    if(!search.equalsIgnoreCase("")){
                        if(selectedbg.equalsIgnoreCase("All")){
                            for (Books book : BooksController.getAllBooks()) {
                                String id = Integer.toString(book.getId());
                                String title = book.getTitle();
                                String author = book.getAuthor();
                                String genre = book.getGenre();
                                if((search.equals(id) || search.equalsIgnoreCase(title) || search.equalsIgnoreCase(author))){
                                    booksPage.model.addRow(new Object[]{id,title,author,genre});
                                }
                            }
                            booksPage.foundedBookLBL.setText(""+booksPage.model.getRowCount());
                        }else if(selectedbg.equalsIgnoreCase("In stock")){
                            for (Books book : BooksController.getAllBooks()) {
                                String id = Integer.toString(book.getId());
                                String title = book.getTitle();
                                String author = book.getAuthor();
                                String genre = book.getGenre();
                                if((search.equals(id) || search.equalsIgnoreCase(title) || search.equalsIgnoreCase(author)) && (book.getStock()!=0)){
                                    booksPage.model.addRow(new Object[]{id,title,author,genre});
                                }
                            }
                            booksPage.foundedBookLBL.setText(""+booksPage.model.getRowCount());
                        }else if(selectedbg.equalsIgnoreCase("Out of stock")){
                            for (Books book : BooksController.getAllBooks()) {
                                String id = Integer.toString(book.getId());
                                String title = book.getTitle();
                                String author = book.getAuthor();
                                String genre = book.getGenre();
                                if((search.equals(id) || search.equalsIgnoreCase(title) || search.equalsIgnoreCase(author)) && (book.getStock()==0)){
                                    booksPage.model.addRow(new Object[]{id,title,author,genre});
                                }
                            }
                            booksPage.foundedBookLBL.setText(""+booksPage.model.getRowCount());
                        }
                    }else{
                        if(selectedbg.equalsIgnoreCase("All")){
                            for (Books book : BooksController.getAllBooks()) {
                                String id = Integer.toString(book.getId());
                                String title = book.getTitle();
                                String author = book.getAuthor();
                                String genre = book.getGenre();
                                booksPage.model.addRow(new Object[]{id,title,author,genre});
                            }
                        }else if(selectedbg.equalsIgnoreCase("In stock")){
                            for (Books book : BooksController.getAllBooks()) {
                                String id = Integer.toString(book.getId());
                                String title = book.getTitle();
                                String author = book.getAuthor();
                                String genre = book.getGenre();
                                if(book.getStock()!=0){
                                    booksPage.model.addRow(new Object[]{id,title,author,genre});
                                }
                            }
                        }else if(selectedbg.equalsIgnoreCase("Out of stock")){
                            for (Books book : BooksController.getAllBooks()) {
                                String id = Integer.toString(book.getId());
                                String title = book.getTitle();
                                String author = book.getAuthor();
                                String genre = book.getGenre();
                                if(book.getStock()==0){
                                    booksPage.model.addRow(new Object[]{id,title,author,genre});
                                }
                            }
                        }
                    }
                }
            }
        });
        
        addMemberPage.addbtn.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                
                String name = addMemberPage.mNameTF.getText();
                String surname = addMemberPage.mSurnameTF.getText();
                String tc = addMemberPage.mtcTF.getText();
                int day = (Integer) addMemberPage.dayJS.getValue();
                int month = (Integer) addMemberPage.monthJS.getValue();
                int year = (Integer) addMemberPage.yearJS.getValue();
                String dob = day + "/" + month + "/" + year; 
                String phoneNumber = addMemberPage.phoneNumberTF.getText();
                String eduStatus = (String) addMemberPage.eduStatusCB.getSelectedItem();
                String gender = "";
                
                if(addMemberPage.mRBTN.isSelected()){
                    gender = "Male";
                }else if(addMemberPage.fRBTN.isSelected()){
                    gender = "Female";
                }
                
                if (name.isEmpty() || surname.isEmpty() || tc.isEmpty() || phoneNumber.isEmpty()) {
                    JOptionPane.showMessageDialog(f, "Please fill in all fields!", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                try {
                    Double.parseDouble(tc);
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(f, "Enter a valid TC ID number!", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                try {
                    Double.parseDouble(phoneNumber);
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(f, "Enter a valid phone number!", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                if (tc.length() != 11) {
                    JOptionPane.showMessageDialog(null, "The TC ID Number must be 11 digits!", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                for (Members member : MembersController.getAllMembers()) {
                    if(tc.equalsIgnoreCase(member.getTc())){
                        JOptionPane.showMessageDialog(f, "This TC ID number is already being used!", "Error", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                }
                
                MembersController.addMember(name, surname, tc, dob, phoneNumber, eduStatus, gender);
                
                int mid = 0;
                
                for (Members member : MembersController.getAllMembers()) {
                    if(tc.equalsIgnoreCase(member.getTc())){
                        mid = member.getId();
                    }
                }
                
                addMemberPage.midTF.setText(""+mid);
                
                JOptionPane.showMessageDialog(f, "The member has been added!", "Information", JOptionPane.INFORMATION_MESSAGE);
                
            }
        });
        
        addMemberPage.refreshBTN.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                
                addMemberPage.mNameTF.setText("");
                addMemberPage.mSurnameTF.setText("");
                addMemberPage.dayJS.setValue(31);
                addMemberPage.monthJS.setValue(12);
                addMemberPage.yearJS.setValue(2024);
                addMemberPage.mtcTF.setText("");
                addMemberPage.phoneNumberTF.setText("");
                addMemberPage.eduStatusCB.setSelectedIndex(0);
                addMemberPage.mRBTN.setSelected(true);
                addMemberPage.fRBTN.setSelected(false);
                addMemberPage.midTF.setText("");
                
            }
        });
        
        membersPage.refreshbtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                
                membersPage.searchTF.setText("");
                membersPage.eduStatusCB.setSelectedIndex(0);
                membersPage.model.setRowCount(0);
                membersPage.aRBTN.setSelected(true);
                membersPage.mRBTN.setSelected(false);
                membersPage.fRBTN.setSelected(false);
                
                membersPage.model.setRowCount(0);
                for (Members member : MembersController.getAllMembers()) {
                    membersPage.model.addRow(new Object[]{member.getId(),member.getGender(),member.getName()+" "+member.getSurname(),member.getEduStatus()});
                }
                membersPage.foundedMembersLBL.setText(""+membersPage.model.getRowCount());
                
            }
        });
        
        membersPage.searchbtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                
                String search = membersPage.searchTF.getText();
                String selected = (String) membersPage.eduStatusCB.getSelectedItem();
                String selectedbg = "";

                for (AbstractButton button : Collections.list(membersPage.bg.getElements())) {
                    if (button.isSelected()) {
                        selectedbg = button.getText();
                        break;
                    }
                }
                
                membersPage.model.setRowCount(0);
                
                if(!selected.equals("")){
                    if(!search.equals("")){
                        if(selectedbg.equals("All")){
                            for (Members member : MembersController.getAllMembers()) {
                                String n = member.getName();
                                String s = member.getSurname();
                                String name = n+" "+s;
                                String id = ""+member.getId();
                                String gender = member.getGender();
                                String eduStatus = member.getEduStatus();
                                if((search.equalsIgnoreCase(n) || search.equalsIgnoreCase(id) || search.equalsIgnoreCase(s) || search.equalsIgnoreCase(name)) && selected.equalsIgnoreCase(eduStatus)){
                                    membersPage.model.addRow(new Object[]{id,gender,name,eduStatus});
                                }
                            }
                            membersPage.foundedMembersLBL.setText(""+membersPage.model.getRowCount());
                        }else if(selectedbg.equals("Male")){
                            for (Members member : MembersController.getAllMembers()) {
                                String n = member.getName();
                                String s = member.getSurname();
                                String name = n+" "+s;
                                String id = ""+member.getId();
                                String gender = member.getGender();
                                String eduStatus = member.getEduStatus();
                                if((search.equalsIgnoreCase(n) || search.equalsIgnoreCase(id) || search.equalsIgnoreCase(s) || search.equalsIgnoreCase(name)) && selected.equalsIgnoreCase(eduStatus) && selectedbg.equals(gender)){
                                    membersPage.model.addRow(new Object[]{id,gender,name,eduStatus});
                                }
                            }
                            membersPage.foundedMembersLBL.setText(""+membersPage.model.getRowCount());
                        }else if(selectedbg.equals("Female")){
                            for (Members member : MembersController.getAllMembers()) {
                                String n = member.getName();
                                String s = member.getSurname();
                                String name = n+" "+s;
                                String id = ""+member.getId();
                                String gender = member.getGender();
                                String eduStatus = member.getEduStatus();
                                if((search.equalsIgnoreCase(n) || search.equalsIgnoreCase(id) || search.equalsIgnoreCase(s) || search.equalsIgnoreCase(name)) && selected.equalsIgnoreCase(eduStatus) && selectedbg.equals(gender)){
                                    membersPage.model.addRow(new Object[]{id,gender,name,eduStatus});
                                }
                            }
                            membersPage.foundedMembersLBL.setText(""+membersPage.model.getRowCount());
                        }
                    }else if(search.equals("")){
                        if(selectedbg.equals("All")){
                            for (Members member : MembersController.getAllMembers()) {
                                String n = member.getName();
                                String s = member.getSurname();
                                String name = n+" "+s;
                                String id = ""+member.getId();
                                String gender = member.getGender();
                                String eduStatus = member.getEduStatus();
                                if(selected.equalsIgnoreCase(eduStatus)){
                                    membersPage.model.addRow(new Object[]{id,gender,name,eduStatus});
                                }
                            }
                            membersPage.foundedMembersLBL.setText(""+membersPage.model.getRowCount());
                        }else if(selectedbg.equals("Male")){
                            for (Members member : MembersController.getAllMembers()) {
                                String n = member.getName();
                                String s = member.getSurname();
                                String name = n+" "+s;
                                String id = ""+member.getId();
                                String gender = member.getGender();
                                String eduStatus = member.getEduStatus();
                                if(selected.equalsIgnoreCase(eduStatus) && selectedbg.equals(gender)){
                                    membersPage.model.addRow(new Object[]{id,gender,name,eduStatus});
                                }
                            }
                            membersPage.foundedMembersLBL.setText(""+membersPage.model.getRowCount());
                        }else if(selectedbg.equals("Female")){
                            for (Members member : MembersController.getAllMembers()) {
                                String n = member.getName();
                                String s = member.getSurname();
                                String name = n+" "+s;
                                String id = ""+member.getId();
                                String gender = member.getGender();
                                String eduStatus = member.getEduStatus();
                                if(selected.equalsIgnoreCase(eduStatus) && selectedbg.equals(gender)){
                                    membersPage.model.addRow(new Object[]{id,gender,name,eduStatus});
                                }
                            }
                            membersPage.foundedMembersLBL.setText(""+membersPage.model.getRowCount());
                        }
                    }
                }else{
                    if(!search.equals("")){
                        if(selectedbg.equals("All")){
                            for (Members member : MembersController.getAllMembers()) {
                                String n = member.getName();
                                String s = member.getSurname();
                                String name = n+" "+s;
                                String id = ""+member.getId();
                                String gender = member.getGender();
                                String eduStatus = member.getEduStatus();
                                if((search.equalsIgnoreCase(n) || search.equalsIgnoreCase(id) || search.equalsIgnoreCase(s) || search.equalsIgnoreCase(name))){
                                    membersPage.model.addRow(new Object[]{id,gender,name,eduStatus});
                                }
                            }
                            membersPage.foundedMembersLBL.setText(""+membersPage.model.getRowCount());
                        }else if(selectedbg.equals("Male")){
                            for (Members member : MembersController.getAllMembers()) {
                                String n = member.getName();
                                String s = member.getSurname();
                                String name = n+" "+s;
                                String id = ""+member.getId();
                                String gender = member.getGender();
                                String eduStatus = member.getEduStatus();
                                if((search.equalsIgnoreCase(n) || search.equalsIgnoreCase(id) || search.equalsIgnoreCase(s) || search.equalsIgnoreCase(name)) && selectedbg.equals(gender)){
                                    membersPage.model.addRow(new Object[]{id,gender,name,eduStatus});
                                }
                            }
                            membersPage.foundedMembersLBL.setText(""+membersPage.model.getRowCount());
                        }else if(selectedbg.equals("Female")){
                            for (Members member : MembersController.getAllMembers()) {
                                String n = member.getName();
                                String s = member.getSurname();
                                String name = n+" "+s;
                                String id = ""+member.getId();
                                String gender = member.getGender();
                                String eduStatus = member.getEduStatus();
                                if((search.equalsIgnoreCase(n) || search.equalsIgnoreCase(id) || search.equalsIgnoreCase(s) || search.equalsIgnoreCase(name)) && selectedbg.equals(gender)){
                                    membersPage.model.addRow(new Object[]{id,gender,name,eduStatus});
                                }
                            }
                            membersPage.foundedMembersLBL.setText(""+membersPage.model.getRowCount());
                        }
                    }else if(search.equals("")){
                        if(selectedbg.equals("All")){
                            for (Members member : MembersController.getAllMembers()) {
                                String n = member.getName();
                                String s = member.getSurname();
                                String name = n+" "+s;
                                String id = ""+member.getId();
                                String gender = member.getGender();
                                String eduStatus = member.getEduStatus();
                                membersPage.model.addRow(new Object[]{id,gender,name,eduStatus});
                                
                            }
                            membersPage.foundedMembersLBL.setText(""+membersPage.model.getRowCount());
                        }else if(selectedbg.equals("Male")){
                            for (Members member : MembersController.getAllMembers()) {
                                String n = member.getName();
                                String s = member.getSurname();
                                String name = n+" "+s;
                                String id = ""+member.getId();
                                String gender = member.getGender();
                                String eduStatus = member.getEduStatus();
                                if(selectedbg.equals(gender)){
                                    membersPage.model.addRow(new Object[]{id,gender,name,eduStatus});
                                }
                            }
                            membersPage.foundedMembersLBL.setText(""+membersPage.model.getRowCount());
                        }else if(selectedbg.equals("Female")){
                            for (Members member : MembersController.getAllMembers()) {
                                String n = member.getName();
                                String s = member.getSurname();
                                String name = n+" "+s;
                                String id = ""+member.getId();
                                String gender = member.getGender();
                                String eduStatus = member.getEduStatus();
                                if(selectedbg.equals(gender)){
                                    membersPage.model.addRow(new Object[]{id,gender,name,eduStatus});
                                }
                            }
                            membersPage.foundedMembersLBL.setText(""+membersPage.model.getRowCount());
                        }
                    }
                }
                 
            }
        });
        
        booksPage.infobtn.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                
                int selectedRow = booksPage.booksT.getSelectedRow();
                
                if (selectedRow != -1) {
                    int bid = Integer.parseInt(booksPage.booksT.getValueAt(selectedRow, 0).toString());
                    Books book = BooksController.getBookById(bid);
                    
                    bInfoFrame.bTitleLbl.setText(book.getTitle());
                    bInfoFrame.bAuthorLbl.setText(book.getAuthor());
                    bInfoFrame.releaseYearLbl.setText(book.getReleaseYear());
                    bInfoFrame.bGenreLbl.setText(book.getGenre());
                    bInfoFrame.NumofPageLbl.setText(book.getNumberOfPage());
                    bInfoFrame.stockLbl.setText(""+book.getStock());
                    bInfoFrame.prefaceTA.setText(book.getPreface());
                    bInfoFrame.model.setRowCount(0);
                    
                    for (RentedBooks rentedBook:RentedBooksController.getAllRBooksByBid(bid)) {
                        int mid = rentedBook.getMemberID();
                        Members member = MembersController.getMemberById(mid);
                        bInfoFrame.model.addRow(new Object[]{mid,member.getName()+" "+member.getSurname(),rentedBook.getRentDate()+""});
                    }
                    bInfoFrame.setVisible(true);
                } else {
                    JOptionPane.showMessageDialog(f, "No book selected!");
                }
                
                
            }
        });
        
        booksPage.editbtn.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                
                int selectedRow = booksPage.booksT.getSelectedRow();
                
                if (selectedRow != -1) {
                    int id = Integer.parseInt(booksPage.booksT.getValueAt(selectedRow, 0).toString());
                    Books book = BooksController.getBookById(id);
                    
                    bEditFrame.bTitleTF.setText(book.getTitle());
                    bEditFrame.bAuthorTF.setText(book.getAuthor());
                    bEditFrame.releaseYearTF.setText(book.getReleaseYear());
                    bEditFrame.bGenreCB.setSelectedItem(book.getGenre());
                    bEditFrame.NumofPageTF.setText(book.getNumberOfPage());
                    bEditFrame.stockTF.setText(""+book.getStock());
                    bEditFrame.prefaceTA.setText(book.getPreface());
                    bEditFrame.bidTF.setText(""+book.getId());
                    
                    bEditFrame.setVisible(true);
                } else {
                    JOptionPane.showMessageDialog(f, "No book selected!");
                }
                
            }
        });
        
        bEditFrame.editBTN.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                
                int bid = Integer.parseInt(bEditFrame.bidTF.getText());
                
                String genre = (String)bEditFrame.bGenreCB.getSelectedItem();
                
                if(bEditFrame.bTitleTF.getText().isEmpty() || bEditFrame.bAuthorTF.getText().isEmpty() || bEditFrame.releaseYearTF.getText().isEmpty()
                        || bEditFrame.NumofPageTF.getText().isEmpty() || bEditFrame.stockTF.getText().toString().isEmpty()){
                    JOptionPane.showMessageDialog(bEditFrame, "Please fill in all fields!", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                try {
                    Integer.parseInt(bEditFrame.releaseYearTF.getText());
                    Integer.parseInt(bEditFrame.NumofPageTF.getText());
                    Integer.parseInt(bEditFrame.stockTF.getText());
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(bEditFrame, "Please enter the correct values!", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                int year = Integer.parseInt(bEditFrame.releaseYearTF.getText());
                
                if (year > 2024) {
                    JOptionPane.showMessageDialog(bEditFrame, "Please enter a valid release year!", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                
                int i = JOptionPane.showConfirmDialog(bEditFrame, "Are you sure you want to edit the informations?", "Confirm",
                        JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
                
                if(i == JOptionPane.YES_OPTION){
                    
                    BooksController.updateBookInfo(bid, bEditFrame.bTitleTF.getText(), bEditFrame.bAuthorTF.getText(), bEditFrame.releaseYearTF.getText(),
                            genre, bEditFrame.NumofPageTF.getText(), Integer.parseInt(bEditFrame.stockTF.getText()), bEditFrame.prefaceTA.getText());
                    
                    booksPage.model.setRowCount(0);
                    for (Books book : BooksController.getAllBooks()) {
                        booksPage.model.addRow(new Object[]{book.getId(),book.getTitle(),book.getAuthor(),book.getGenre()});
                    }
                    booksPage.foundedBookLBL.setText(""+booksPage.model.getRowCount());
                
                    bEditFrame.setVisible(false);
                    JOptionPane.showMessageDialog(f, "The informations has been edited!", "Information", JOptionPane.INFORMATION_MESSAGE);
                    
                }
                
            }
        });
        
        membersPage.infobtn.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                
                int selectedRow = membersPage.membersT.getSelectedRow();
                
                if (selectedRow != -1) {
                    int mid = Integer.parseInt(membersPage.membersT.getValueAt(selectedRow, 0).toString());
                    Members member = MembersController.getMemberById(mid);
                    
                    mInfoFrame.mNameLBL.setText(member.getName());
                    mInfoFrame.mSurnameLBL.setText(member.getSurname());
                    mInfoFrame.mTcLBL.setText(member.getTc());
                    mInfoFrame.mDobLBL.setText(member.getDob());
                    mInfoFrame.mEduStatusLBL.setText(member.getEduStatus());
                    mInfoFrame.midLBL.setText(""+member.getId());
                    mInfoFrame.mPhoneNumberLBL.setText(member.getPhoneNum());
                    mInfoFrame.mGenderLBL.setText(member.getGender());
                    mInfoFrame.mFineLBL.setText(member.getFine()+" TL");
                    
                    mInfoFrame.model.setRowCount(0);
                    for (RentedBooks rentedBook:RentedBooksController.getAllRBooksByMid(mid)) {
                        int bid = rentedBook.getBookID();
                        Books book = BooksController.getBookById(bid);
                        mInfoFrame.model.addRow(new Object[]{bid,book.getTitle(),book.getAuthor(),rentedBook.getDueDate()});
                    }
                    
                    mInfoFrame.setVisible(true);
                } else {
                    JOptionPane.showMessageDialog(f, "No member selected!");
                }
                
            }
        });
        
        membersPage.editbtn.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                
                int selectedRow = membersPage.membersT.getSelectedRow();
                
                if (selectedRow != -1) {
                    int id = Integer.parseInt(membersPage.membersT.getValueAt(selectedRow, 0).toString());
                    Members member = MembersController.getMemberById(id);
                    
                    mEditFrame.mNameTF.setText(member.getName());
                    mEditFrame.mSurnameTF.setText(member.getSurname());
                    mEditFrame.mtcTF.setText(member.getTc());
                    mEditFrame.phoneNumberTF.setText(member.getPhoneNum());
                    mEditFrame.eduStatusCB.setSelectedItem(member.getEduStatus());
                    if(member.getGender().equals("Male")){
                        mEditFrame.mRBTN.setSelected(true);
                    }else{
                        mEditFrame.fRBTN.setSelected(true);
                    }
                    String[] parts = member.getDob().split("/");
                    int d = Integer.parseInt(parts[0]);
                    int m = Integer.parseInt(parts[1]);
                    int y = Integer.parseInt(parts[2]);
                    mEditFrame.dayJS.setValue(d);
                    mEditFrame.monthJS.setValue(m);
                    mEditFrame.yearJS.setValue(y);
                    mEditFrame.midTF.setText(""+member.getId());
                    
                    mEditFrame.setVisible(true);
                } else {
                    JOptionPane.showMessageDialog(f, "No member selected!");
                }
                
            }
        });
        
        mEditFrame.editBTN.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                
                String gender = "";
                
                if(mEditFrame.mRBTN.isSelected()){
                    gender = "Male";
                }else if(mEditFrame.fRBTN.isSelected()){
                    gender = "Female";
                }
                
                if (mEditFrame.mNameTF.getText().isEmpty() || mEditFrame.mSurnameTF.getText().isEmpty() 
                        || mEditFrame.mtcTF.getText().isEmpty() || mEditFrame.phoneNumberTF.getText().isEmpty()) {
                    JOptionPane.showMessageDialog(mEditFrame, "Please fill in all fields!", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                try {
                    Double.parseDouble(mEditFrame.mtcTF.getText());
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(mEditFrame, "Enter a valid TC ID number!", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                try {
                    Double.parseDouble(mEditFrame.phoneNumberTF.getText());
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(mEditFrame, "Enter a valid phone number!", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                if (mEditFrame.mtcTF.getText().length() != 11) {
                    JOptionPane.showMessageDialog(mEditFrame, "The TC ID Number must be 11 digits!", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                
                int mid = Integer.parseInt(mEditFrame.midTF.getText());
                
                
                for(Members member:MembersController.getAllMembers()) {
                    if(mEditFrame.mtcTF.getText().equalsIgnoreCase(member.getTc()) && 
                            !mEditFrame.mtcTF.getText().equalsIgnoreCase(mEditFrame.mtcTF.getText())){
                        JOptionPane.showMessageDialog(mEditFrame, "This TC ID number is already being used!", "Error", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                }
                
                int day = (Integer) mEditFrame.dayJS.getValue();
                int month = (Integer) mEditFrame.monthJS.getValue();
                int year = (Integer) mEditFrame.yearJS.getValue();
                String dob = day + "/" + month + "/" + year; 
                
                int i = JOptionPane.showConfirmDialog(mEditFrame, "Are you sure you want to edit the informations?", "Confirm",
                        JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
                
                if(i == JOptionPane.YES_OPTION){
                    
                    MembersController.updateMemberInfo(mid, mEditFrame.mNameTF.getText(), mEditFrame.mSurnameTF.getText(), mEditFrame.mtcTF.getText(), dob,
                            mEditFrame.phoneNumberTF.getText(), (String)mEditFrame.eduStatusCB.getSelectedItem(), gender);
                    
                    membersPage.model.setRowCount(0);
                    
                    for (Members member : MembersController.getAllMembers()) {
                        membersPage.model.addRow(new Object[]{member.getId(),member.getGender(),member.getName()+" "+member.getSurname(),member.getEduStatus()});
                    }
                    membersPage.foundedMembersLBL.setText(""+membersPage.model.getRowCount());
                    
                    mEditFrame.setVisible(false);
                    JOptionPane.showMessageDialog(f, "The informations has been edited!", "Information", JOptionPane.INFORMATION_MESSAGE);
                    
                }
                
            }
        });
        
        booksPage.deletebtn.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                
                int selectedRow = booksPage.booksT.getSelectedRow();
                
                if (selectedRow != -1) {
                    int id = Integer.parseInt(booksPage.booksT.getValueAt(selectedRow, 0).toString());
                    Books book = BooksController.getBookById(id);
                    
                    int i = JOptionPane.showConfirmDialog(f, "Are you sure you want to delete the selected book?", "Confirm",
                        JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
                
                    if(i == JOptionPane.YES_OPTION){
                        
                        BooksController.deleteBookById(book.getId());
                        
                        booksPage.model.setRowCount(0);
                        for (Books book1 : BooksController.getAllBooks()) {
                            booksPage.model.addRow(new Object[]{book1.getId(),book1.getTitle(),book1.getAuthor(),book1.getGenre()});
                        }
                        booksPage.foundedBookLBL.setText(""+booksPage.model.getRowCount());
                        
                        JOptionPane.showMessageDialog(f, "The book was deleted!", "Information", JOptionPane.INFORMATION_MESSAGE);
                        }
                } else {
                    JOptionPane.showMessageDialog(f, "No book selected!");
                }
                
            }
        });
        
        membersPage.deletebtn.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                
                int selectedRow = membersPage.membersT.getSelectedRow();
                
                if (selectedRow != -1) {
                    int id = Integer.parseInt(membersPage.membersT.getValueAt(selectedRow, 0).toString());
                    
                    int i = JOptionPane.showConfirmDialog(f, "Are you sure you want to delete the selected member?", "Confirm",
                        JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
                
                    if(i == JOptionPane.YES_OPTION){
                        
                        MembersController.deleteMemberById(id);
                        
                        membersPage.model.setRowCount(0);
                        for (Members member : MembersController.getAllMembers()) {
                            membersPage.model.addRow(new Object[]{member.getId(),member.getGender(),member.getName()+" "+member.getSurname(),member.getEduStatus()});
                        }
                        membersPage.foundedMembersLBL.setText(""+membersPage.model.getRowCount());
                        
                        JOptionPane.showMessageDialog(f, "The member was deleted!", "Information", JOptionPane.INFORMATION_MESSAGE);
                        }
                } else {
                    JOptionPane.showMessageDialog(f, "No member selected!");
                }
                
            }
        });
        
        booksPage.rentbtn.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                
                int selectedRow = booksPage.booksT.getSelectedRow();
                
                if (selectedRow != -1) {
                    int bid = Integer.parseInt(booksPage.booksT.getValueAt(selectedRow, 0).toString());
                    Books book = BooksController.getBookById(bid);
                    
                    
                    bRentFrame.choosenBookLbl.setText(book.getId()+" - "+book.getTitle()+" - "+book.getAuthor());
                    bRentFrame.graceLBL.setText("(Grace: "+BooksController.calculateGrace(Integer.parseInt(book.getNumberOfPage()))+" day)");
                    
                    bRentFrame.model.setRowCount(0);
                    for (Members member : MembersController.getAllMembers()) {
                        bRentFrame.model.addRow(new Object[]{member.getId(),member.getName(),member.getSurname()});
                    }
                    bRentFrame.setVisible(true);
                    
                } else {
                    JOptionPane.showMessageDialog(f, "No book selected!");
                }
            }
        });
        
        membersPage.returnbtn.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                
                int selectedRow = membersPage.membersT.getSelectedRow();
                
                if (selectedRow != -1) {
                    int mid = Integer.parseInt(membersPage.membersT.getValueAt(selectedRow, 0).toString());
                    Members member = MembersController.getMemberById(mid);
                    
                    if(RentedBooksController.getAllRBooksByMid(mid).isEmpty()){
                        JOptionPane.showMessageDialog(f, "The selected member has not rented a book yet!", "Error", JOptionPane.ERROR_MESSAGE);
                        return;
                    }else{
                        mReturnFrame.choosenMemberLBL.setText(member.getId()+" - "+member.getName()+" "+member.getSurname());
                        
                        mReturnFrame.model.setRowCount(0);
                        for (RentedBooks rentedBook:RentedBooksController.getAllRBooksByMid(mid)) {
                            int bid = rentedBook.getBookID();
                            Books book = BooksController.getBookById(bid);
                            mReturnFrame.model.addRow(new Object[]{bid,book.getTitle(),book.getAuthor(),rentedBook.getDueDate()});
                        }
                        
                        mReturnFrame.setVisible(true);
                    }
                    
                } else {
                    JOptionPane.showMessageDialog(f, "No member selected!");
                }
            }
        });
        
        bRentFrame.searchBTN.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                
                String search = bRentFrame.memberTF.getText();
                
                bRentFrame.model.setRowCount(0);
                
                for (Members member:MembersController.getAllMembers()) {
                    if(search.equalsIgnoreCase(member.getName()+" "+member.getSurname())){
                        for (Members member1:MembersController.getAllMembers()) {
                            if(search.equalsIgnoreCase(member1.getName()+" "+member1.getSurname())){
                                bRentFrame.model.addRow(new Object[]{member1.getId(),member1.getName(),member1.getSurname()});
                            }
                        }
                        return;
                    }else if(search.equalsIgnoreCase(member.getName()) || search.equalsIgnoreCase(member.getSurname()) || search.equalsIgnoreCase(""+member.getId())){
                        for (Members member1:MembersController.getAllMembers()) {
                            if(search.equalsIgnoreCase(member1.getName()) || search.equalsIgnoreCase(member1.getSurname()) || search.equalsIgnoreCase(""+member1.getId())){
                                bRentFrame.model.addRow(new Object[]{member1.getId(),member1.getName(),member1.getSurname()});
                            }
                        }
                        return;
                    }
                }
            }
        });
        
        bRentFrame.refreshBTN.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                
                bRentFrame.memberTF.setText("");
                
                bRentFrame.model.setRowCount(0);
                for (Members member:MembersController.getAllMembers()) {
                    bRentFrame.model.addRow(new Object[]{member.getId(),member.getName(),member.getSurname()});
                }
                
            }
        });
        
        bRentFrame.rentBTN.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                
                int selectedRow = bRentFrame.memberTable.getSelectedRow();
                
                if (selectedRow != -1) {
                    int mid = Integer.parseInt(bRentFrame.memberTable.getValueAt(selectedRow, 0).toString());
                    Members member = MembersController.getMemberById(mid);
                    
                    String[] str = bRentFrame.choosenBookLbl.getText().split(" - ");
                    int bid = Integer.parseInt(str[0]);
                    Books book = BooksController.getBookById(bid);
                    
                    int stock = book.getStock();
                    
                    for (RentedBooks rentedBook:RentedBooksController.getAllRBooksByMid(mid)) {
                        if((""+rentedBook.getBookID()).equalsIgnoreCase(""+bid)){
                            JOptionPane.showMessageDialog(bRentFrame, "The selected book has already been rented!", "Error", JOptionPane.ERROR_MESSAGE);
                            return;
                        }
                    }
                    
                    if(member.getFine() != 0){
                        JOptionPane.showMessageDialog(bRentFrame, "The member have to pay fine first!", "Error", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                    
                    if(RentedBooksController.getAllRBooksByMid(mid).size() > 2){
                        JOptionPane.showMessageDialog(bRentFrame, "A member can rent a maximum of 3 books!!", "Error", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                    
                    if(stock<1){
                        JOptionPane.showMessageDialog(bRentFrame, "The selected book is out of stock!", "Error", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                    
                    int i = JOptionPane.showConfirmDialog(bRentFrame, "Are you sure you want to rent?", "Confirm",
                        JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
                
                    if(i == JOptionPane.YES_OPTION){
                        
                        LocalDate rentD = LocalDate.now();
                        LocalDate dueD = BooksController.calculateDueDate(rentD, Integer.parseInt(book.getNumberOfPage()));
        
                        RentedBooksController.addRentedBook(mid, bid, ""+rentD, ""+dueD);
                        ReturnedBooksController.addReturnedBook(mid, bid, ""+rentD, ""+dueD);
                        BooksController.updateBookStock(bid, stock-1);
                        
                        bRentFrame.setVisible(false);
                        
                        JOptionPane.showMessageDialog(f, "The book was rented!(Due Date: "+dueD+")", "Information", JOptionPane.INFORMATION_MESSAGE);
                        
                    }
                    
                } else {
                    JOptionPane.showMessageDialog(bRentFrame, "No member selected!");
                }
                
            }
        });
        
        mReturnFrame.returnBTN.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                
                int selectedRow = mReturnFrame.booksTable.getSelectedRow();
                
                if (selectedRow != -1) {
                    int bid = Integer.parseInt(mReturnFrame.booksTable.getValueAt(selectedRow, 0).toString());
                    Books book = BooksController.getBookById(bid);
                    
                    String[] str = mReturnFrame.choosenMemberLBL.getText().split(" - ");
                    int mid = Integer.parseInt(str[0]);
                    Members member = MembersController.getMemberById(mid);
                    
                    int stock = book.getStock();
                    
                    int i = JOptionPane.showConfirmDialog(mReturnFrame, "Are you sure you want to retrun?", "Confirm",
                        JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
                
                    if(i == JOptionPane.YES_OPTION){
                        
                        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
                        
                        String returnD = ""+LocalDate.now();
                        //String rentD = RentedBooksController.getRBooksByBid(mid, bid).getRentDate();
                        String dueD = RentedBooksController.getRBooksByBid(mid, bid).getDueDate();
                        
                        ReturnedBooksController.addReturnDate(mid, bid, returnD);
                        int fine = MembersController.calculatePenalty(LocalDate.parse(dueD,formatter), LocalDate.now());
                        
                        MembersController.updateMemberFine(mid, member.getFine()+fine);
                        
                        RentedBooksController.deleteRentedBookById(mid, bid);
                        BooksController.updateBookStock(bid, stock+1);
                        
                        mReturnFrame.setVisible(false);
                        
                        JOptionPane.showMessageDialog(f, "The book was returned!", "Information", JOptionPane.INFORMATION_MESSAGE);
                    }
                } else {
                    JOptionPane.showMessageDialog(mReturnFrame, "No book selected!");
                }
            }
        });
        
        mInfoFrame.payBTN.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                
                int mid = Integer.parseInt(mInfoFrame.midLBL.getText());
                Members member = MembersController.getMemberById(mid);
                int fine = member.getFine();
                
                String str = mInfoFrame.mFineLBL.getText();
                String[] parca = str.split(" ");
                if(Integer.parseInt(parca[0])==0){
                    JOptionPane.showMessageDialog(mInfoFrame, "There is no fine!","Error",JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                String amountInput = JOptionPane.showInputDialog(mInfoFrame, "Enter the amount you want to pay:(Max "+fine+")", "Pay Fine", JOptionPane.PLAIN_MESSAGE);
                
                if (amountInput == null || amountInput.isEmpty()) {
                    JOptionPane.showMessageDialog(mInfoFrame, "The pay transaction has been cancelled.", "Information", JOptionPane.INFORMATION_MESSAGE);
                    return;
                }
                
                try {
                    int amount = Integer.parseInt(amountInput);
                    if (amount <= 0 || amount>fine) {
                        JOptionPane.showMessageDialog(mInfoFrame, "You have entered an invalid amount. Please try again.", "Error", JOptionPane.ERROR_MESSAGE);
                    } else {
                        int newFine = fine-amount;
                        MembersController.updateMemberFine(mid, newFine);
                        mInfoFrame.mFineLBL.setText(newFine+" TL");
                        JOptionPane.showMessageDialog(mInfoFrame, "The payoff is successful! The remaining fine: " + newFine + " TL", "Successful", JOptionPane.INFORMATION_MESSAGE);
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(mInfoFrame, "You have entered an invalid amount. Please try again.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        
        statisticsPage.booksBTN.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                statisticsBooksPage.setVisible(true);
                statisticsMembersPage.setVisible(false);
                statisticsMostPage.setVisible(false);
                
                statisticsPage.booksBTN.setBackground(Color.WHITE);
                statisticsPage.membersBTN.setBackground(Color.LIGHT_GRAY);
                statisticsPage.mostBTN.setBackground(Color.LIGHT_GRAY);
                
                statisticsBooksPage.model.setRowCount(0);
                for (ReturnedBooks returnedBook:ReturnedBooksController.getAllBooks()) {
                    int mid = returnedBook.getMemberID();
                    int bid = returnedBook.getBookID();
                    String rentD = returnedBook.getRentDate();
                    String returnD = returnedBook.getReturnDate();
                    String dueD = returnedBook.getDueDate();
                    
                    Members member = MembersController.getMemberById(mid);
                    Books book = BooksController.getBookById(bid);
                    
                    String gender = member.getGender();
                    String nm = member.getName()+" "+member.getSurname();
                    String eduStatu = member.getEduStatus();
                    
                    String title = book.getTitle();
                    String author = book.getAuthor();
                    String genre = book.getGenre();
                    
                    statisticsBooksPage.model.addRow(new Object[]{""+mid,gender,nm,eduStatu,""+bid,title,author,genre,rentD,returnD});
                }
                statisticsBooksPage.totalLBL.setText(""+statisticsBooksPage.model.getRowCount());
                
            }
        });
        
        statisticsPage.membersBTN.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                statisticsBooksPage.setVisible(false);
                statisticsMembersPage.setVisible(true);
                statisticsMostPage.setVisible(false);
                
                statisticsPage.booksBTN.setBackground(Color.LIGHT_GRAY);
                statisticsPage.membersBTN.setBackground(Color.WHITE);
                statisticsPage.mostBTN.setBackground(Color.LIGHT_GRAY);
                
                statisticsMembersPage.model.setRowCount(0);
                for (ReturnedBooks returnedBook:ReturnedBooksController.getAllBooks()) {
                    int mid = returnedBook.getMemberID();
                    int bid = returnedBook.getBookID();
                    String rentD = returnedBook.getRentDate();
                    String returnD = returnedBook.getReturnDate();
                    String dueD = returnedBook.getDueDate();
                    
                    Members member = MembersController.getMemberById(mid);
                    Books book = BooksController.getBookById(bid);
                    
                    String gender = member.getGender();
                    String nm = member.getName()+" "+member.getSurname();
                    String eduStatu = member.getEduStatus();
                    
                    String title = book.getTitle();
                    String author = book.getAuthor();
                    String genre = book.getGenre();
                    
                    statisticsMembersPage.model.addRow(new Object[]{""+mid,gender,nm,eduStatu,""+bid,title,author,genre,rentD,returnD});
                }
                statisticsMembersPage.totalLBL.setText(""+statisticsMembersPage.model.getRowCount());
            }
        });
        
        statisticsPage.mostBTN.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                statisticsBooksPage.setVisible(false);
                statisticsMembersPage.setVisible(false);
                statisticsMostPage.setVisible(true);
                
                statisticsPage.booksBTN.setBackground(Color.LIGHT_GRAY);
                statisticsPage.membersBTN.setBackground(Color.LIGHT_GRAY);
                statisticsPage.mostBTN.setBackground(Color.WHITE);
                
                int mid = ReturnedBooksController.findMostMember(ReturnedBooksController.getAllBooks());
                int bid = ReturnedBooksController.findMostBook(ReturnedBooksController.getAllBooks());
                int ssbid = ReturnedBooksController.findMostSecondaryBook(ReturnedBooksController.getAllBooks());
                int hsbid = ReturnedBooksController.findMostHighSchoolBook(ReturnedBooksController.getAllBooks());
                int usbid = ReturnedBooksController.findMostUniversityBook(ReturnedBooksController.getAllBooks());
                int nsbid = ReturnedBooksController.findMostNotStudentBook(ReturnedBooksController.getAllBooks());
                
                Members member = MembersController.getMemberById(mid);
                String gender = member.getGender();
                String nm = member.getName()+" "+member.getSurname();
                String eduStatu = member.getEduStatus();
                
                Books book = BooksController.getBookById(bid);
                String title = book.getTitle();
                String author = book.getAuthor();
                String genre = book.getGenre();
                
                Books book1 = BooksController.getBookById(ssbid);
                String title1 = book1.getTitle();
                String author1 = book1.getAuthor();
                String genre1 = book1.getGenre();
                
                Books book2 = BooksController.getBookById(hsbid);
                String title2 = book2.getTitle();
                String author2 = book2.getAuthor();
                String genre2 = book2.getGenre();
                
                Books book3 = BooksController.getBookById(usbid);
                String title3 = book3.getTitle();
                String author3 = book3.getAuthor();
                String genre3 = book3.getGenre();
                
                Books book4 = BooksController.getBookById(nsbid);
                String title4 = book4.getTitle();
                String author4 = book4.getAuthor();
                String genre4 = book4.getGenre();
                
                statisticsMostPage.memberTF.setText(mid+" - "+gender+" - "+nm+" - "+eduStatu);
                statisticsMostPage.bookTF.setText(bid+" - "+title+" - "+author+" - "+genre);
                statisticsMostPage.ssTF.setText(ssbid+" - "+title1+" - "+author1+" - "+genre1);
                statisticsMostPage.hsTF.setText(hsbid+" - "+title2+" - "+author2+" - "+genre2);
                statisticsMostPage.usTF.setText(usbid+" - "+title3+" - "+author3+" - "+genre3);
                statisticsMostPage.nsTF.setText(nsbid+" - "+title4+" - "+author4+" - "+genre4);
                
                
            }
        });
        
        statisticsBooksPage.searchBTN.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                
                String search = statisticsBooksPage.searchTF.getText();
                String sGenre = (String) statisticsBooksPage.genreCB.getSelectedItem();
                Boolean isSelected = statisticsBooksPage.delayCHB.isSelected();
                
                statisticsBooksPage.model.setRowCount(0);
                
                if(!sGenre.equalsIgnoreCase("")){
                    if(!search.equalsIgnoreCase("")){
                        if(isSelected==false){
                            for (ReturnedBooks returnedBook:ReturnedBooksController.getAllBooks()) {
                                int mid = returnedBook.getMemberID();
                                int bid = returnedBook.getBookID();
                                String rentD = returnedBook.getRentDate();
                                String returnD = returnedBook.getReturnDate();
                                String dueD = returnedBook.getDueDate();
                                
                                Members member = MembersController.getMemberById(mid);
                                String gender = member.getGender();
                                String nm = member.getName()+" "+member.getSurname();
                                String eduStatu = member.getEduStatus();
                                
                                Books book = BooksController.getBookById(bid);
                                String title = book.getTitle();
                                String author = book.getAuthor();
                                String genre = book.getGenre();
                                
                                if((search.equals(""+bid) || search.equalsIgnoreCase(title) || search.equalsIgnoreCase(author)) && sGenre.equalsIgnoreCase(genre)){
                                    statisticsBooksPage.model.addRow(new Object[]{""+mid,gender,nm,eduStatu,""+bid,title,author,genre,rentD,returnD});
                                }
                            }
                            statisticsBooksPage.totalLBL.setText(""+statisticsBooksPage.model.getRowCount());
                        }else{
                            for (ReturnedBooks returnedBook:ReturnedBooksController.getAllBooks()) {
                                int mid = returnedBook.getMemberID();
                                int bid = returnedBook.getBookID();
                                String rentD = returnedBook.getRentDate();
                                String returnD = returnedBook.getReturnDate();
                                String dueD = returnedBook.getDueDate();
                                
                                Members member = MembersController.getMemberById(mid);
                                String gender = member.getGender();
                                String nm = member.getName()+" "+member.getSurname();
                                String eduStatu = member.getEduStatus();
                                
                                Books book = BooksController.getBookById(bid);
                                String title = book.getTitle();
                                String author = book.getAuthor();
                                String genre = book.getGenre();
                                
                                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
                                LocalDate dueDate = LocalDate.parse(dueD,formatter);
                                LocalDate returnDate = LocalDate.parse(returnD,formatter);
                                int overdueDays = (int) ChronoUnit.DAYS.between(dueDate, returnDate);
                                
                                if((search.equals(""+bid) || search.equalsIgnoreCase(title) || search.equalsIgnoreCase(author)) && sGenre.equalsIgnoreCase(genre) && (overdueDays>0)){
                                    statisticsBooksPage.model.addRow(new Object[]{""+mid,gender,nm,eduStatu,""+bid,title,author,genre,rentD,returnD});
                                }
                            }
                            statisticsBooksPage.totalLBL.setText(""+statisticsBooksPage.model.getRowCount());
                        }
                    }else{
                        if(isSelected==false){
                            for (ReturnedBooks returnedBook:ReturnedBooksController.getAllBooks()) {
                                int mid = returnedBook.getMemberID();
                                int bid = returnedBook.getBookID();
                                String rentD = returnedBook.getRentDate();
                                String returnD = returnedBook.getReturnDate();
                                String dueD = returnedBook.getDueDate();
                                
                                Members member = MembersController.getMemberById(mid);
                                String gender = member.getGender();
                                String nm = member.getName()+" "+member.getSurname();
                                String eduStatu = member.getEduStatus();
                                
                                Books book = BooksController.getBookById(bid);
                                String title = book.getTitle();
                                String author = book.getAuthor();
                                String genre = book.getGenre();
                                
                                if(sGenre.equalsIgnoreCase(genre)){
                                    statisticsBooksPage.model.addRow(new Object[]{""+mid,gender,nm,eduStatu,""+bid,title,author,genre,rentD,returnD});
                                }
                            }
                            statisticsBooksPage.totalLBL.setText(""+statisticsBooksPage.model.getRowCount());
                        }else{
                            for (ReturnedBooks returnedBook:ReturnedBooksController.getAllBooks()) {
                                int mid = returnedBook.getMemberID();
                                int bid = returnedBook.getBookID();
                                String rentD = returnedBook.getRentDate();
                                String returnD = returnedBook.getReturnDate();
                                String dueD = returnedBook.getDueDate();
                                
                                Members member = MembersController.getMemberById(mid);
                                String gender = member.getGender();
                                String nm = member.getName()+" "+member.getSurname();
                                String eduStatu = member.getEduStatus();
                                
                                Books book = BooksController.getBookById(bid);
                                String title = book.getTitle();
                                String author = book.getAuthor();
                                String genre = book.getGenre();
                                
                                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
                                LocalDate dueDate = LocalDate.parse(dueD,formatter);
                                LocalDate returnDate = LocalDate.parse(returnD,formatter);
                                int overdueDays = (int) ChronoUnit.DAYS.between(dueDate, returnDate);
                                
                                if(sGenre.equalsIgnoreCase(genre) && (overdueDays>0)){
                                    statisticsBooksPage.model.addRow(new Object[]{""+mid,gender,nm,eduStatu,""+bid,title,author,genre,rentD,returnD});
                                }
                            }
                            statisticsBooksPage.totalLBL.setText(""+statisticsBooksPage.model.getRowCount());
                        }
                    }
                }else{
                    if(!search.equalsIgnoreCase("")){
                        if(isSelected==false){
                            for (ReturnedBooks returnedBook:ReturnedBooksController.getAllBooks()) {
                                int mid = returnedBook.getMemberID();
                                int bid = returnedBook.getBookID();
                                String rentD = returnedBook.getRentDate();
                                String returnD = returnedBook.getReturnDate();
                                String dueD = returnedBook.getDueDate();
                                
                                Members member = MembersController.getMemberById(mid);
                                String gender = member.getGender();
                                String nm = member.getName()+" "+member.getSurname();
                                String eduStatu = member.getEduStatus();
                                
                                Books book = BooksController.getBookById(bid);
                                String title = book.getTitle();
                                String author = book.getAuthor();
                                String genre = book.getGenre();
                                
                                if(search.equals(""+bid) || search.equalsIgnoreCase(title) || search.equalsIgnoreCase(author)){
                                    statisticsBooksPage.model.addRow(new Object[]{""+mid,gender,nm,eduStatu,""+bid,title,author,genre,rentD,returnD});
                                }
                            }
                            statisticsBooksPage.totalLBL.setText(""+statisticsBooksPage.model.getRowCount());
                        }else{
                            for (ReturnedBooks returnedBook:ReturnedBooksController.getAllBooks()) {
                                int mid = returnedBook.getMemberID();
                                int bid = returnedBook.getBookID();
                                String rentD = returnedBook.getRentDate();
                                String returnD = returnedBook.getReturnDate();
                                String dueD = returnedBook.getDueDate();
                                
                                Members member = MembersController.getMemberById(mid);
                                String gender = member.getGender();
                                String nm = member.getName()+" "+member.getSurname();
                                String eduStatu = member.getEduStatus();
                                
                                Books book = BooksController.getBookById(bid);
                                String title = book.getTitle();
                                String author = book.getAuthor();
                                String genre = book.getGenre();
                                
                                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
                                LocalDate dueDate = LocalDate.parse(dueD,formatter);
                                LocalDate returnDate = LocalDate.parse(returnD,formatter);
                                int overdueDays = (int) ChronoUnit.DAYS.between(dueDate, returnDate);
                                
                                if((search.equals(""+bid) || search.equalsIgnoreCase(title) || search.equalsIgnoreCase(author)) && (overdueDays>0)){
                                    statisticsBooksPage.model.addRow(new Object[]{""+mid,gender,nm,eduStatu,""+bid,title,author,genre,rentD,returnD});
                                }
                            }
                            statisticsBooksPage.totalLBL.setText(""+statisticsBooksPage.model.getRowCount());
                        }
                    }else{
                        if(isSelected==false){
                            for (ReturnedBooks returnedBook:ReturnedBooksController.getAllBooks()) {
                                int mid = returnedBook.getMemberID();
                                int bid = returnedBook.getBookID();
                                String rentD = returnedBook.getRentDate();
                                String returnD = returnedBook.getReturnDate();
                                String dueD = returnedBook.getDueDate();
                                
                                Members member = MembersController.getMemberById(mid);
                                String gender = member.getGender();
                                String nm = member.getName()+" "+member.getSurname();
                                String eduStatu = member.getEduStatus();
                                
                                Books book = BooksController.getBookById(bid);
                                String title = book.getTitle();
                                String author = book.getAuthor();
                                String genre = book.getGenre();
                                
                                statisticsBooksPage.model.addRow(new Object[]{""+mid,gender,nm,eduStatu,""+bid,title,author,genre,rentD,returnD});
                            }
                            statisticsBooksPage.totalLBL.setText(""+statisticsBooksPage.model.getRowCount());
                        }else{
                            for (ReturnedBooks returnedBook:ReturnedBooksController.getAllBooks()) {
                                int mid = returnedBook.getMemberID();
                                int bid = returnedBook.getBookID();
                                String rentD = returnedBook.getRentDate();
                                String returnD = returnedBook.getReturnDate();
                                String dueD = returnedBook.getDueDate();
                                
                                Members member = MembersController.getMemberById(mid);
                                String gender = member.getGender();
                                String nm = member.getName()+" "+member.getSurname();
                                String eduStatu = member.getEduStatus();
                                
                                Books book = BooksController.getBookById(bid);
                                String title = book.getTitle();
                                String author = book.getAuthor();
                                String genre = book.getGenre();
                                
                                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
                                LocalDate dueDate = LocalDate.parse(dueD,formatter);
                                LocalDate returnDate = LocalDate.parse(returnD,formatter);
                                int overdueDays = (int) ChronoUnit.DAYS.between(dueDate, returnDate);
                                
                                if(overdueDays>0){
                                    statisticsBooksPage.model.addRow(new Object[]{""+mid,gender,nm,eduStatu,""+bid,title,author,genre,rentD,returnD});
                                }
                            }
                            statisticsBooksPage.totalLBL.setText(""+statisticsBooksPage.model.getRowCount());
                        }
                    }
                }
            }
        });
        
        statisticsBooksPage.refreshBTN.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                
                statisticsBooksPage.searchTF.setText("");
                statisticsBooksPage.delayCHB.setSelected(false);
                statisticsBooksPage.genreCB.setSelectedIndex(0);
                
                statisticsBooksPage.model.setRowCount(0);
                for (ReturnedBooks returnedBook:ReturnedBooksController.getAllBooks()) {
                    int mid = returnedBook.getMemberID();
                    int bid = returnedBook.getBookID();
                    String rentD = returnedBook.getRentDate();
                    String returnD = returnedBook.getReturnDate();
                    String dueD = returnedBook.getDueDate();
                    
                    Members member = MembersController.getMemberById(mid);
                    Books book = BooksController.getBookById(bid);
                    
                    String gender = member.getGender();
                    String nm = member.getName()+" "+member.getSurname();
                    String eduStatu = member.getEduStatus();
                    
                    String title = book.getTitle();
                    String author = book.getAuthor();
                    String genre = book.getGenre();
                    
                    statisticsBooksPage.model.addRow(new Object[]{""+mid,gender,nm,eduStatu,""+bid,title,author,genre,rentD,returnD});
                }
                statisticsBooksPage.totalLBL.setText(""+statisticsBooksPage.model.getRowCount());
                
            }
        });
        
        statisticsMembersPage.searchBTN.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                
                String search = statisticsMembersPage.searchTF.getText();
                String selected = (String) statisticsMembersPage.eduStatusCB.getSelectedItem();
                String selectedbg = "";
                for (AbstractButton button : Collections.list(statisticsMembersPage.bg.getElements())) {
                    if (button.isSelected()) {
                        selectedbg = button.getText();
                        break;
                    }
                }
                
                statisticsMembersPage.model.setRowCount(0);
                
                if(!selected.equals("")){
                    if(!search.equals("")){
                        if(selectedbg.equals("All")){
                            for (ReturnedBooks returnedBook:ReturnedBooksController.getAllBooks()) {
                                int mid = returnedBook.getMemberID();
                                int bid = returnedBook.getBookID();
                                String rentD = returnedBook.getRentDate();
                                String returnD = returnedBook.getReturnDate();
                                String dueD = returnedBook.getDueDate();
                                
                                Members member = MembersController.getMemberById(mid);
                                Books book = BooksController.getBookById(bid);
                                
                                String gender = member.getGender();
                                String n = member.getName();
                                String s = member.getSurname();
                                String nm = member.getName()+" "+member.getSurname();
                                String eduStatus = member.getEduStatus();
                                
                                String title = book.getTitle();
                                String author = book.getAuthor();
                                String genre = book.getGenre();
                                if((search.equalsIgnoreCase(n) || search.equalsIgnoreCase(""+mid) || search.equalsIgnoreCase(s) || search.equalsIgnoreCase(nm)) && selected.equalsIgnoreCase(eduStatus)){
                                    statisticsMembersPage.model.addRow(new Object[]{""+mid,gender,nm,eduStatus,""+bid,title,author,genre,rentD,returnD});
                                }
                            }
                            statisticsMembersPage.totalLBL.setText(""+statisticsMembersPage.model.getRowCount());
                        }else if(selectedbg.equals("Male")){
                            for (ReturnedBooks returnedBook:ReturnedBooksController.getAllBooks()) {
                                int mid = returnedBook.getMemberID();
                                int bid = returnedBook.getBookID();
                                String rentD = returnedBook.getRentDate();
                                String returnD = returnedBook.getReturnDate();
                                String dueD = returnedBook.getDueDate();
                                
                                Members member = MembersController.getMemberById(mid);
                                Books book = BooksController.getBookById(bid);
                                
                                String gender = member.getGender();
                                String n = member.getName();
                                String s = member.getSurname();
                                String nm = member.getName()+" "+member.getSurname();
                                String eduStatus = member.getEduStatus();
                                
                                String title = book.getTitle();
                                String author = book.getAuthor();
                                String genre = book.getGenre();
                                if((search.equalsIgnoreCase(n) || search.equalsIgnoreCase(""+mid) || search.equalsIgnoreCase(s) || search.equalsIgnoreCase(nm)) && selected.equalsIgnoreCase(eduStatus) && selectedbg.equals(gender)){
                                    statisticsMembersPage.model.addRow(new Object[]{""+mid,gender,nm,eduStatus,""+bid,title,author,genre,rentD,returnD});
                                }
                            }
                            statisticsMembersPage.totalLBL.setText(""+statisticsMembersPage.model.getRowCount());
                        }else if(selectedbg.equals("Female")){
                            for (ReturnedBooks returnedBook:ReturnedBooksController.getAllBooks()) {
                                int mid = returnedBook.getMemberID();
                                int bid = returnedBook.getBookID();
                                String rentD = returnedBook.getRentDate();
                                String returnD = returnedBook.getReturnDate();
                                String dueD = returnedBook.getDueDate();
                                
                                Members member = MembersController.getMemberById(mid);
                                Books book = BooksController.getBookById(bid);
                                
                                String gender = member.getGender();
                                String n = member.getName();
                                String s = member.getSurname();
                                String nm = member.getName()+" "+member.getSurname();
                                String eduStatus = member.getEduStatus();
                                
                                String title = book.getTitle();
                                String author = book.getAuthor();
                                String genre = book.getGenre();
                                if((search.equalsIgnoreCase(n) || search.equalsIgnoreCase(""+mid) || search.equalsIgnoreCase(s) || search.equalsIgnoreCase(nm)) && selected.equalsIgnoreCase(eduStatus) && selectedbg.equals(gender)){
                                    statisticsMembersPage.model.addRow(new Object[]{""+mid,gender,nm,eduStatus,""+bid,title,author,genre,rentD,returnD});
                                }
                            }
                            statisticsMembersPage.totalLBL.setText(""+statisticsMembersPage.model.getRowCount());
                        }
                    }else if(search.equals("")){
                        if(selectedbg.equals("All")){
                            for (ReturnedBooks returnedBook:ReturnedBooksController.getAllBooks()) {
                                int mid = returnedBook.getMemberID();
                                int bid = returnedBook.getBookID();
                                String rentD = returnedBook.getRentDate();
                                String returnD = returnedBook.getReturnDate();
                                String dueD = returnedBook.getDueDate();
                                
                                Members member = MembersController.getMemberById(mid);
                                Books book = BooksController.getBookById(bid);
                                
                                String gender = member.getGender();
                                String n = member.getName();
                                String s = member.getSurname();
                                String nm = member.getName()+" "+member.getSurname();
                                String eduStatus = member.getEduStatus();
                                
                                String title = book.getTitle();
                                String author = book.getAuthor();
                                String genre = book.getGenre();
                                if(selected.equalsIgnoreCase(eduStatus)){
                                    statisticsMembersPage.model.addRow(new Object[]{""+mid,gender,nm,eduStatus,""+bid,title,author,genre,rentD,returnD});
                                }
                            }
                            statisticsMembersPage.totalLBL.setText(""+statisticsMembersPage.model.getRowCount());
                        }else if(selectedbg.equals("Male")){
                            for (ReturnedBooks returnedBook:ReturnedBooksController.getAllBooks()) {
                                int mid = returnedBook.getMemberID();
                                int bid = returnedBook.getBookID();
                                String rentD = returnedBook.getRentDate();
                                String returnD = returnedBook.getReturnDate();
                                String dueD = returnedBook.getDueDate();
                                
                                Members member = MembersController.getMemberById(mid);
                                Books book = BooksController.getBookById(bid);
                                
                                String gender = member.getGender();
                                String n = member.getName();
                                String s = member.getSurname();
                                String nm = member.getName()+" "+member.getSurname();
                                String eduStatus = member.getEduStatus();
                                
                                String title = book.getTitle();
                                String author = book.getAuthor();
                                String genre = book.getGenre();
                                if(selected.equalsIgnoreCase(eduStatus) && selectedbg.equals(gender)){
                                    statisticsMembersPage.model.addRow(new Object[]{""+mid,gender,nm,eduStatus,""+bid,title,author,genre,rentD,returnD});
                                }
                            }
                            statisticsMembersPage.totalLBL.setText(""+statisticsMembersPage.model.getRowCount());
                        }else if(selectedbg.equals("Female")){
                            for (ReturnedBooks returnedBook:ReturnedBooksController.getAllBooks()) {
                                int mid = returnedBook.getMemberID();
                                int bid = returnedBook.getBookID();
                                String rentD = returnedBook.getRentDate();
                                String returnD = returnedBook.getReturnDate();
                                String dueD = returnedBook.getDueDate();
                                
                                Members member = MembersController.getMemberById(mid);
                                Books book = BooksController.getBookById(bid);
                                
                                String gender = member.getGender();
                                String n = member.getName();
                                String s = member.getSurname();
                                String nm = member.getName()+" "+member.getSurname();
                                String eduStatus = member.getEduStatus();
                                
                                String title = book.getTitle();
                                String author = book.getAuthor();
                                String genre = book.getGenre();
                                if(selected.equalsIgnoreCase(eduStatus) && selectedbg.equals(gender)){
                                    statisticsMembersPage.model.addRow(new Object[]{""+mid,gender,nm,eduStatus,""+bid,title,author,genre,rentD,returnD});
                                }
                            }
                            statisticsMembersPage.totalLBL.setText(""+statisticsMembersPage.model.getRowCount());
                        }
                    }
                }else{
                    if(!search.equals("")){
                        if(selectedbg.equals("All")){
                            for (ReturnedBooks returnedBook:ReturnedBooksController.getAllBooks()) {
                                int mid = returnedBook.getMemberID();
                                int bid = returnedBook.getBookID();
                                String rentD = returnedBook.getRentDate();
                                String returnD = returnedBook.getReturnDate();
                                String dueD = returnedBook.getDueDate();
                                
                                Members member = MembersController.getMemberById(mid);
                                Books book = BooksController.getBookById(bid);
                                
                                String gender = member.getGender();
                                String n = member.getName();
                                String s = member.getSurname();
                                String nm = member.getName()+" "+member.getSurname();
                                String eduStatus = member.getEduStatus();
                                
                                String title = book.getTitle();
                                String author = book.getAuthor();
                                String genre = book.getGenre();
                                if((search.equalsIgnoreCase(n) || search.equalsIgnoreCase(""+mid) || search.equalsIgnoreCase(s) || search.equalsIgnoreCase(nm))){
                                    statisticsMembersPage.model.addRow(new Object[]{""+mid,gender,nm,eduStatus,""+bid,title,author,genre,rentD,returnD});
                                }
                            }
                            statisticsMembersPage.totalLBL.setText(""+statisticsMembersPage.model.getRowCount());
                        }else if(selectedbg.equals("Male")){
                            for (ReturnedBooks returnedBook:ReturnedBooksController.getAllBooks()) {
                                int mid = returnedBook.getMemberID();
                                int bid = returnedBook.getBookID();
                                String rentD = returnedBook.getRentDate();
                                String returnD = returnedBook.getReturnDate();
                                String dueD = returnedBook.getDueDate();
                                
                                Members member = MembersController.getMemberById(mid);
                                Books book = BooksController.getBookById(bid);
                                
                                String gender = member.getGender();
                                String n = member.getName();
                                String s = member.getSurname();
                                String nm = member.getName()+" "+member.getSurname();
                                String eduStatus = member.getEduStatus();
                                
                                String title = book.getTitle();
                                String author = book.getAuthor();
                                String genre = book.getGenre();
                                if((search.equalsIgnoreCase(n) || search.equalsIgnoreCase(""+mid) || search.equalsIgnoreCase(s) || search.equalsIgnoreCase(nm)) && selectedbg.equals(gender)){
                                    statisticsMembersPage.model.addRow(new Object[]{""+mid,gender,nm,eduStatus,""+bid,title,author,genre,rentD,returnD});
                                }
                            }
                            statisticsMembersPage.totalLBL.setText(""+statisticsMembersPage.model.getRowCount());
                        }else if(selectedbg.equals("Female")){
                            for (ReturnedBooks returnedBook:ReturnedBooksController.getAllBooks()) {
                                int mid = returnedBook.getMemberID();
                                int bid = returnedBook.getBookID();
                                String rentD = returnedBook.getRentDate();
                                String returnD = returnedBook.getReturnDate();
                                String dueD = returnedBook.getDueDate();
                                
                                Members member = MembersController.getMemberById(mid);
                                Books book = BooksController.getBookById(bid);
                                
                                String gender = member.getGender();
                                String n = member.getName();
                                String s = member.getSurname();
                                String nm = member.getName()+" "+member.getSurname();
                                String eduStatus = member.getEduStatus();
                                
                                String title = book.getTitle();
                                String author = book.getAuthor();
                                String genre = book.getGenre();
                                if((search.equalsIgnoreCase(n) || search.equalsIgnoreCase(""+mid) || search.equalsIgnoreCase(s) || search.equalsIgnoreCase(nm)) && selectedbg.equals(gender)){
                                    statisticsMembersPage.model.addRow(new Object[]{""+mid,gender,nm,eduStatus,""+bid,title,author,genre,rentD,returnD});
                                }
                            }
                            statisticsMembersPage.totalLBL.setText(""+statisticsMembersPage.model.getRowCount());
                        }
                    }else if(search.equals("")){
                        if(selectedbg.equals("All")){
                            for (ReturnedBooks returnedBook:ReturnedBooksController.getAllBooks()) {
                                int mid = returnedBook.getMemberID();
                                int bid = returnedBook.getBookID();
                                String rentD = returnedBook.getRentDate();
                                String returnD = returnedBook.getReturnDate();
                                String dueD = returnedBook.getDueDate();
                                
                                Members member = MembersController.getMemberById(mid);
                                Books book = BooksController.getBookById(bid);
                                
                                String gender = member.getGender();
                                String n = member.getName();
                                String s = member.getSurname();
                                String nm = member.getName()+" "+member.getSurname();
                                String eduStatus = member.getEduStatus();
                                
                                String title = book.getTitle();
                                String author = book.getAuthor();
                                String genre = book.getGenre();
                                
                                statisticsMembersPage.model.addRow(new Object[]{""+mid,gender,nm,eduStatus,""+bid,title,author,genre,rentD,returnD});
                                
                            }
                            statisticsMembersPage.totalLBL.setText(""+statisticsMembersPage.model.getRowCount());
                        }else if(selectedbg.equals("Male")){
                            for (ReturnedBooks returnedBook:ReturnedBooksController.getAllBooks()) {
                                int mid = returnedBook.getMemberID();
                                int bid = returnedBook.getBookID();
                                String rentD = returnedBook.getRentDate();
                                String returnD = returnedBook.getReturnDate();
                                String dueD = returnedBook.getDueDate();
                                
                                Members member = MembersController.getMemberById(mid);
                                Books book = BooksController.getBookById(bid);
                                
                                String gender = member.getGender();
                                String n = member.getName();
                                String s = member.getSurname();
                                String nm = member.getName()+" "+member.getSurname();
                                String eduStatus = member.getEduStatus();
                                
                                String title = book.getTitle();
                                String author = book.getAuthor();
                                String genre = book.getGenre();
                                if(selectedbg.equals(gender)){
                                    statisticsMembersPage.model.addRow(new Object[]{""+mid,gender,nm,eduStatus,""+bid,title,author,genre,rentD,returnD});
                                }
                            }
                            statisticsMembersPage.totalLBL.setText(""+statisticsMembersPage.model.getRowCount());
                        }else if(selectedbg.equals("Female")){
                            for (ReturnedBooks returnedBook:ReturnedBooksController.getAllBooks()) {
                                int mid = returnedBook.getMemberID();
                                int bid = returnedBook.getBookID();
                                String rentD = returnedBook.getRentDate();
                                String returnD = returnedBook.getReturnDate();
                                String dueD = returnedBook.getDueDate();
                                
                                Members member = MembersController.getMemberById(mid);
                                Books book = BooksController.getBookById(bid);
                                
                                String gender = member.getGender();
                                String n = member.getName();
                                String s = member.getSurname();
                                String nm = member.getName()+" "+member.getSurname();
                                String eduStatus = member.getEduStatus();
                                
                                String title = book.getTitle();
                                String author = book.getAuthor();
                                String genre = book.getGenre();
                                if(selectedbg.equals(gender)){
                                    statisticsMembersPage.model.addRow(new Object[]{""+mid,gender,nm,eduStatus,""+bid,title,author,genre,rentD,returnD});
                                }
                            }
                            statisticsMembersPage.totalLBL.setText(""+statisticsMembersPage.model.getRowCount());
                        }
                    }
                }
            }
        });
        
        statisticsMembersPage.refreshBTN.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                
                statisticsMembersPage.searchTF.setText("");
                statisticsMembersPage.eduStatusCB.setSelectedIndex(0);
                statisticsMembersPage.aRBTN.setSelected(true);
                statisticsMembersPage.fRBTN.setSelected(false);
                statisticsMembersPage.mRBTN.setSelected(false);
                
                statisticsMembersPage.model.setRowCount(0);
                for (ReturnedBooks returnedBook:ReturnedBooksController.getAllBooks()) {
                    int mid = returnedBook.getMemberID();
                    int bid = returnedBook.getBookID();
                    String rentD = returnedBook.getRentDate();
                    String returnD = returnedBook.getReturnDate();
                    String dueD = returnedBook.getDueDate();
                    
                    Members member = MembersController.getMemberById(mid);
                    Books book = BooksController.getBookById(bid);
                    
                    String gender = member.getGender();
                    String nm = member.getName()+" "+member.getSurname();
                    String eduStatu = member.getEduStatus();
                    
                    String title = book.getTitle();
                    String author = book.getAuthor();
                    String genre = book.getGenre();
                    
                    statisticsMembersPage.model.addRow(new Object[]{""+mid,gender,nm,eduStatu,""+bid,title,author,genre,rentD,returnD});
                }
                statisticsMembersPage.totalLBL.setText(""+statisticsMembersPage.model.getRowCount());
                
            }
        });
        
        statisticsMostPage.pdfBTN.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                
                //ReturnedBooksController.createPdf(f);
                
                
            }
        });
        
        
        
        
        
        
        
        f.add(loginPage);
        f.add(registerPage);
        f.add(mainPage);
        
        
        f.setVisible(true);
        
    }
    
}
