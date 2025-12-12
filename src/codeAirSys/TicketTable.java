package codeAirSys;
import java .util.ArrayList;
public class TicketTable {
    private ArrayList<Ticket>ticketList;

    public TicketTable() {
        ticketList = new ArrayList<> ();
    }
    public void addTicket(Ticket ticket){
        ticketList.add(ticket);
        System.out.println("Ticket with ID : "+ticket.getTicketId()+ " is added successfuly");
    }

    public void printFlights(){
        if(ticketList.isEmpty())
            System.out.println("no ticket avalable now");
        else{
            for (Ticket ticket : ticketList) {
                ticket.printReceipt();
            }
        }
    }
}
