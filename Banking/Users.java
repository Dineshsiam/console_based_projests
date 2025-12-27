package Banking; 

public abstract class Users{
    private String name;
    private int userId;
    private String emailId;
    private String phoneNo;
    private String passWord;
    Users(int userId, String name, String email, String password, String phone){
        this.name=name;
        this.userId=userId;
        this.emailId=email;
        this.passWord=password;
        this.phoneNo=phone;
    }
    public String getName(){
        return this.name;
    }

    public void setName(String name){
        this.name=name;
    }

    public int getUserId(){
        return this.userId;
    }
    public void setUserId(int userId){
        this.userId=userId;
    }

    public void setMail(String mail){
        this.emailId=mail;
    }

    public String getMail(){
        return this.emailId;
    }

    public void setPass(String pass){
        this.passWord=pass;
    }
    public String getPass(){
        return this.passWord;
    }

    public void setPhoneNumber(String phoneNo){
        this.phoneNo=phoneNo;
    }
    public String getPhoneNumber(){
        return this.phoneNo;
    }
    public abstract String role();
}