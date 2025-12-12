package codeAirSys;

public class CreditCardPayment extends Ticket {
    
    
    public CreditCardPayment(int ticketId, String passengerName, int flightNum, double totalAmount) {
        super(ticketId, passengerName, flightNum, totalAmount);
    }

    @Override
    public void processPayment() {
         if(validatePayment())
        System.out.println("your payment with credit card is successfully done");
        else
        System.out.println("your payment with credit card is fail");           
        
    }    
}
