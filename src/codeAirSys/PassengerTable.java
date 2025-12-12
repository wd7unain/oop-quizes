package codeAirSys;
import java.util.ArrayList;
public class PassengerTable {
 
    private ArrayList<Passenger> passengerList;

    public PassengerTable() {
        passengerList = new ArrayList<>();
    }
    public void addPassengr(Passenger psg){
        passengerList.add(psg);
        System.out.println("Passenger"+psg.getName()+"is added successfully");
    }
    
    public void printPassengers(){
        if(passengerList.isEmpty()){
            System.out.println("no passengers yet");
        }else{
            for (Passenger psg : passengerList) {
                psg.showInfo();
            }
        }
    }
    
    
}
