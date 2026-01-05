package Model;

public class Members {
    
    private int id;
    private String name;
    private String surname;
    private String tc;
    private String dob;
    private String phoneNum;
    private String eduStatus;
    private String gender;
    private int fine;

    public Members(int id, String name, String surname, String tc, String dob, String phoneNum, String eduStatus, String gender, int fine) {
        this.id = id;
        this.name = name;
        this.surname = surname;
        this.tc = tc;
        this.dob = dob;
        this.phoneNum = phoneNum;
        this.eduStatus = eduStatus;
        this.gender = gender;
        this.fine = fine;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getSurname() {
        return surname;
    }

    public String getTc() {
        return tc;
    }

    public String getDob() {
        return dob;
    }

    public String getPhoneNum() {
        return phoneNum;
    }

    public String getEduStatus() {
        return eduStatus;
    }

    public String getGender() {
        return gender;
    }

    public int getFine() {
        return fine;
    }
    
    
    
    
    
    
}
