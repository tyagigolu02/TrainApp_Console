import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class BookingService {
    private List<Train> trains = new ArrayList<>();
    private List<Ticket> tickets = new ArrayList<>();

    public BookingService() {
        trains.add(new Train(101,"Rajdhani Express","Delhi","Nagpur",100));
        trains.add(new Train(102,"Karnataka Express","Bengaluru","Kolkata",200));
        trains.add(new Train(103,"Sangam","Kashi","Meerut",60));
        trains.add(new Train(104,"Meerut Express","Meerut","Delhi",50));
        trains.add(new Train(105,"Delhi Express","Delhi","Bengaluru",500));
    }

    public List<Train> searchTrain(String source,  String destination) {
        List<Train> res = new  ArrayList<>();
        for(Train t:trains){
            if(t.getSource().equals(source) && t.getDestination().equals(destination)){
                res.add(t);
            }
        }
        return res;
    }

    public Ticket bookTicket(User user, int trainId, int seatCount) {
        for(Train t:trains){
            if(t.getTrainId()==trainId){
                if(t.bookSeat(seatCount)){
                    Ticket ticket = new Ticket(user,t,seatCount);
                    tickets.add(ticket);
                    return ticket;
                }
                else{
                    System.out.println("No enough seat.....");
                    return null;
                }
            }
        }
        System.out.println("Train ID not found...");
        return null;
    }

    public List<Train> seeAllTrains() {
        List<Train> res = new  ArrayList<>();
        for(Train t:trains){
            res.add(t);
        }
        return res;
    }

    public List<Ticket> seeAllTickets() {
        List<Ticket> res = new  ArrayList<>();
        for(Ticket t:tickets){
            res.add(t);
        }
        return res;
    }

    public boolean cancelTicket(int ticketId, User user) {
        Iterator<Ticket> it = tickets.iterator();
        while(it.hasNext()){
            Ticket t = it.next();
            if(t.getTicketId() == ticketId && t.getUser().getUsername().equalsIgnoreCase(user.getUsername())){
                Train train = t.getTrain();
                train.cancelSeat(t.getSeatBooked());
                it.remove();
                System.out.println("Ticket "+ticketId+" cancelled successfully...");
                return true;
            }
        }
        System.out.println("Ticket ID not found...");
        return false;
    }

    public void listAllTrains(){
        System.out.println("Lis of All Trains...");
        for(Train t:trains){
            System.out.println(t);
        }
    }

    public List<Ticket> getTicketByUser(User currentUser) {
        List<Ticket> res = new  ArrayList<>();
        for(Ticket t:tickets){
            if(t.getUser().getUsername().equalsIgnoreCase(currentUser.getUsername())){
                res.add(t);
            }
        }
        return res;
    }
}
