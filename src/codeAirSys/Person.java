package codeAirSys;
public abstract class Person {
    private String name;
    private String email;
    private String phoNum;
    
    public Person(String name, String email, String phoNum) {
        this.name = name;
        this.setEmail(email);
        this.setPhoNum(phoNum);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        if (email.endsWith("@gmail.com"))
        this.email = email;
        else
            System.err.println("its not contain '@'");
    }

    public String getPhoNum() {
        return phoNum;
    }

    public void setPhoNum(String phoNum) {
        if(digCount(phoNum)==10)
        this.phoNum = phoNum;
        else 
            System.err.println("the number should contain 10 digits");
    }
    
    protected int digCount(String num){
        return (num.matches("\\d{10}"))?num.length():0;
    }

    public abstract void showInfo();
}
