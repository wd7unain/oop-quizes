package codeAirSys;

public class MobilePayment extends Ticket{
 
    public MobilePayment(int ticketId, String passengerName, int flightNum, double totalAmount) {
        super(ticketId, passengerName, flightNum, totalAmount);
    }

    @Override
    public void processPayment() {
        if(validatePayment())
        System.out.println("your payment with MobilePayment is successfully done");
        else
        System.out.println("your payment with MobilePayment is fail");
        
    }
    
    
}
//PassengerTable, FlightTable, and TicketTable