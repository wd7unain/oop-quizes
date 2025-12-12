package codeAirSys;

public class Flight implements Bookable {
    private int fliNum;
    
    private int avlseats;
    private String destination;
    private double ticketPrice;
    public Flight(int fliNum, int avlseats, String destination,
            double ticketPrice) {
        this.setFliNum(fliNum);
        this.setAvlseats(avlseats);
        this.setDestination(destination);
        this.setTicketPrice(ticketPrice);
    }
    public int getFliNum() {
        return fliNum;
    }
    public void setFliNum(int fliNum) {
        if(fliNum>=0)
        this.fliNum = fliNum;
        else 
            System.out.println("invalid flight num can't be negative");
    }
    public int getAvlseats() {
        return avlseats;
    }
    public void setAvlseats(int avlseats) {
        if(avlseats >=0)
        this.avlseats = avlseats;
        else
            System.out.println("invalid seet num");
    }
    public String getDestination() {
        return destination;
    }
    public void setDestination(String destination) {
        if(destination!=null)
        this.destination = destination;
        else
           System.out.println("invalid can't be empty"); 
    }
    public double getTicketPrice() {
        return ticketPrice;
    }
    public void setTicketPrice(double ticketPrice) {
        if(ticketPrice>0)
        this.ticketPrice = ticketPrice;
        else
            System.out.println("invalid ticket price");
    }
    //deletable
    public void showInfo() {
         System.out.println("Flight Details:");
        System.out.println("flight number: " + getFliNum());
        System.out.println("availiable seats: " + getAvlseats());
        System.out.println("destination : " + getDestination());
        System.out.println("tckt price : " + getTicketPrice());
        System.out.println("-------------------------");
        
    }
    @Override
    public boolean avalability(int numOfSeat) {
       return  (numOfSeat<=getAvlseats())?true:false;
        
    }
    @Override
    public boolean book(int numOfSeat) {
        if(avalability(numOfSeat)){
        setAvlseats(getAvlseats()-numOfSeat);    
        return true;
        }else{
            return false;
        }
    }

    

    
}
