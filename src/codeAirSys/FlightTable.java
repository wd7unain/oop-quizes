package codeAirSys;
import java.util.ArrayList;
public class FlightTable {
    private ArrayList<Flight>flightList;

    public FlightTable() {
        flightList = new ArrayList<>() ;
    }
    
    public void addFlight(Flight flight){
        flightList.add(flight);
        System.out.println("Flight with number : "+flight.getFliNum()+ " is added successfuly");
    }

    public void printFlights(){
        if(flightList.isEmpty())
            System.out.println("no flights avalable now");
        else{
            for (Flight flight : flightList) {
                flight.showInfo();
            }
        }
    }

    public  Flight serchFlight(int flightNum){
        for (Flight f : flightList) {
            if(f.getFliNum()==flightNum)
                return f;        
        }
        return null;
    }
}
