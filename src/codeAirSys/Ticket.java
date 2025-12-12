package codeAirSys;

public abstract class Ticket  implements Payable {
    private int ticketId;
    private String passengerName;
    private int flightNum;
    private double totalAmount;

    public Ticket(int ticketId, String passengerName, int flightNum, double totalAmount) {
        this.ticketId = ticketId;
        this.passengerName = passengerName;
        this.flightNum = flightNum;
        this.totalAmount = totalAmount;
    }

    public int getTicketId() {
        return ticketId;
    }

    public void setTicketId(int ticketId) {
        this.ticketId = ticketId;
    }

    public String getPassengerName() {
        return passengerName;
    }

    public void setPassengerName(String passengerName) {
        this.passengerName = passengerName;
    }

    public int getFlightNum() {
        return flightNum;
    }

    public void setFlightNum(int flightNum) {
        this.flightNum = flightNum;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    @Override
     public abstract void processPayment(); //{
    //     if(validatePayment())
    //     System.out.println("successful");
    //     else
    //     System.out.println("fail");    
        
    // }

    @Override
    public boolean validatePayment() {
       return (totalAmount>0)?true:false;
         
    }

    @Override
    public void printReceipt() {

        System.out.println("=======tiket Details=========");
        System.out.println("ticket id: " +getTicketId());
        System.out.println("passenger: " +getPassengerName());
        System.out.println("Flight No: " +getFlightNum());
        System.out.println("total amount: "+getTotalAmount()+"$");
         
    }
     
    
    
    
    
}
