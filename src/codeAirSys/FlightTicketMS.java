package codeAirSys;
import java.util.Scanner;
public class FlightTicketMS {

    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);

        PassengerTable psgTable =new PassengerTable();
        FlightTable flightTable =new FlightTable();
        TicketTable ticketTable=new TicketTable();
        boolean exit=false;
        double totalAmount;
        int confirmedSeats=0;
        //, , , and 
        try {
                    while (!exit) {
            System.out.println("Chose one option please :");
            System.out.println("1-register passengers");
            System.out.println("2-create flight records");
            System.out.println("3-book flights");
            System.out.println("4-process payments");
            System.out.println("5-exit");
           
            int choise=sc.nextInt();
            sc.nextLine();
            switch (choise) {
                case 1:
                    System.out.println("Enter passenger name: ");
                    String name=sc.nextLine();
                    System.out.println("Enter passenger email: ");
                    String email=sc.nextLine();
                    System.out.println("Enter passenger phone: ");
                    String phone=sc.nextLine();
                    System.out.println("Enter passenger passport number:");
                    String passportNum=sc.nextLine();

                    Passenger psg=new Passenger(name, email, phone, passportNum);
                    psgTable.addPassengr(psg);
                    break;
                case 2:
                    System.out.println("Enter flight number: ");
                    int fliNum =sc.nextInt();
                    System.out.println("Enter availiable seats: ");
                    int seats=sc.nextInt();
                    sc.nextLine();
                    System.out.println("Enter destination : ");
                    String destin=sc.nextLine();
                    System.out.println("Enter ticket price : ");
                    double tickPrice=sc.nextDouble();

                    Flight flight=new Flight(fliNum, seats, destin, tickPrice);
                    flightTable.addFlight(flight);
                    break;
                case 3:
                    System.out.println("Enter flight number: ");
                    int fliNumm= sc.nextInt();
                    Flight flight2=flightTable.serchFlight(fliNumm);
                    if (flight2==null) {
                        System.out.println("Flight not found"); ///
                        break;
                    }else{
                        System.out.println("Enter number of seats: ");
                        int numSeat= sc.nextInt();
                        if(flight2.book(numSeat)){
                           System.out.println("flight booked succefuly");
                           confirmedSeats=numSeat ;
                           flight2.showInfo();
                        }else{
                           System.out.println("sorry seats there is no seats enough , the current seats"+flight2.getAvlseats());
                        }
                    }
                    break;  

                case 4:
                    System.out.println("Enter ticket ID: ");
                    int ticketId =sc.nextInt();
                    sc.nextLine();
                    System.out.println("Enter passenger name: ");
                    String pNme=sc.nextLine();
                    System.out.println("Enter flight number: ");
                    int fliNuum =sc.nextInt();
                    Flight flight3=flightTable.serchFlight(fliNuum);
                    
                    if (flight3==null) {
                        System.out.println("Flight not found"); ///
                        break;
                    }else
                         totalAmount=confirmedSeats*flight3.getTicketPrice();
                    
                    System.out.println("Chose a payment method :");
                    System.out.println("1-Pay via Credit Card  :");
                    System.out.println("1-Pay via Mobaile pay  :");
                    int ch=sc.nextInt();
                        switch (ch) {
                            case 1:
                                CreditCardPayment ccp=new CreditCardPayment(ticketId, pNme, fliNuum, totalAmount );
                                ccp.processPayment();
                                ccp.printReceipt();
                                Ticket tc =ccp;
                                ticketTable.addTicket(tc);
                                break;
                                case 2:
                                MobilePayment mp=new MobilePayment(ticketId, pNme, fliNuum, totalAmount );
                                mp.processPayment();
                                mp.printReceipt();
                                Ticket tm=mp;
                                ticketTable.addTicket(tm);
                                break;
                        
                            default:
                                break;
                        }
                    
                    
                    break;    
                default:
                    exit=true;
                    break;
            }
        }
        } catch (Exception e) {
            System.out.println("ERROR : "+e.getMessage());
        }
        sc.close();
    }
    
}
