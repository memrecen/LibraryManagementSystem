package Model;

public class Users {
    
    private String userName;
    private String password;
    private String name;
    private String surname;
    private String dob;
    private String tc;
    private String email;
    public static String thisuser;
    
    public Users(String userName, String password, String name, String surname, String dob, String tc, String email) {
        this.userName = userName;
        this.password = password;
        this.name = name;
        this.surname = surname;
        this.dob = dob;
        this.tc = tc;
        this.email = email;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public String getDob() {
        return dob;
    }

    public void setDob(String dob) {
        this.dob = dob;
    }

    public String getTc() {
        return tc;
    }

    public void setTc(String tc) {
        this.tc = tc;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
    
    
    
    
    
    

    
    
    
    
    
    
    
}
