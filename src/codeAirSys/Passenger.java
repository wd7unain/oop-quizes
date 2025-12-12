package codeAirSys;
public class Passenger extends Person  {
private String passNum ;

public Passenger(String name, String email, String phoNum, String passNum) {
    super(name, email, phoNum);
    this.setPassNum(passNum);
}

public String getPassNum() {
    return passNum;
}

public void setPassNum(String passNum) {
     if(passNum == null)
        System.err.println("cant be null");
    else 
        this.passNum = passNum;
}

@Override
public void showInfo() {
        System.out.println("Passenger Details:");
        System.out.println("Name: " + getName());
        System.out.println("Email: " + getEmail());
        System.out.println("Phone: " + getPhoNum());
        System.out.println("Passport No: " + getPassNum());
        System.out.println("-------------------------");    
}

      
}
