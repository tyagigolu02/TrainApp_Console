import java.util.List;
import java.util.Scanner;

public class IRCTCApp {

    private final Scanner sc =  new Scanner(System.in);
    private final UserService userService = new UserService();
    private final BookingService bookingService = new BookingService();

    public static void main(String[] args) {
        new  IRCTCApp().start();
    }

    public void start(){
        while(true){
            System.out.println("------Welcome to IRCTC App------");
            if(!userService.isLoggedIn()){
                System.out.println("1. Register User : ");
                System.out.println("2. Login User : ");
                System.out.println("3. Exit : ");
                System.out.print("Enter your choice : ");

                int choice = sc.nextInt();
                switch(choice){
                    case 1 -> register();
                    case 2 -> login();
                    case 3 -> exitApp();
                    default -> System.out.println("Wrong choice");
                }
            }
            else{
                showUserMenu();
            }
        }
    }

    public void register(){
        System.out.print("Enter your username : ");
        String username = sc.next();
        System.out.print("Enter your password : ");
        String password = sc.next();
        System.out.print("Enter your full name : ");
        String fullName = sc.next();
        sc.nextLine();
        System.out.print("Enter your contact : ");
        String contact = sc.next();
        System.out.print("Enter your email : ");
        String email = sc.next();


        userService.registerUser(password, username, email, fullName, contact);
    }

    public void login(){
        System.out.print("Enter your username : ");
        String username = sc.next();
        System.out.print("Enter your password : ");
        String password = sc.next();

        userService.loginUser(username, password);
    }

    public void exitApp(){
        System.out.println("Thank you for using IRCTC App");
        System.exit(0);
    }

    private void showUserMenu(){
        while(userService.isLoggedIn()){
            System.out.println("------User Menu------");
            System.out.println("1. Search Train : ");
            System.out.println("2. Book Ticket : ");
            System.out.println("3. View My Tickets : ");
            System.out.println("4. Cancel Tickets : ");
            System.out.println("5. View All Trains : ");
            System.out.println("6. Logout : ");
            System.out.println("Enter Choice : ");

            int choice = sc.nextInt();
            switch(choice){
                case 1 -> searchTrain();
                case 2 -> bookTicket();
                case 3 -> viewMyTicket();
                case 4 -> cancelTicket();
                case 5 -> bookingService.listAllTrains();
                case 6 -> userService.logoutUser();
                default -> System.out.println("Wrong choice");
            }
        }
    }

    private void searchTrain(){
        System.out.print("Enter source station : ");
        String srcStation = sc.next();
        System.out.print("Enter destination station : ");
        String destStation = sc.next();

        List<Train> trains = bookingService.searchTrain(srcStation, destStation);
        if(trains.isEmpty()){
            System.out.println("Train not found");
            return;
        }
        System.out.println("Train found");
        for(Train t:trains){
            System.out.println(t);
        }

        System.out.print("Do you want to book ticket ? (yes/no) : ");
        String bookTicket = sc.next();
        if(bookTicket.equalsIgnoreCase("yes")){
            System.out.print("Enter Train Id to book : ");
            int trainId = sc.nextInt();
            System.out.print("Enter number of seats to book : ");
            int seats = sc.nextInt();

            Ticket ticket = bookingService.bookTicket(userService.getCurrentUser(),trainId,seats);
            if(ticket != null){
                System.out.println("Booking successful");
                System.out.println(ticket);
            }
        }
        else{
            System.out.println("Returning to user menu....");
        }
    }

    private void bookTicket(){
        System.out.print("Enter source station : ");
        String srcStation = sc.next();
        System.out.print("Enter destination station : ");
        String destStation = sc.next();

        List<Train> trains = bookingService.searchTrain(srcStation, destStation);
        if(trains.isEmpty()){
            System.out.println("No Trains available for booking");
            return;
        }
        System.out.println("Available Trains for booking");
        for(Train t:trains){
            System.out.println(t);
        }

        System.out.print("Do you want to book ticket ? (yes/no) : ");
        String bookTicket = sc.next();
        if(bookTicket.equalsIgnoreCase("yes")){
            System.out.print("Enter Train Id to book : ");
            int trainId = sc.nextInt();
            System.out.print("Enter number of seats to book : ");
            int seats = sc.nextInt();

            Ticket ticket = bookingService.bookTicket(userService.getCurrentUser(),trainId,seats);
            if(ticket != null){
                System.out.println("Booking successful");
                System.out.println(ticket);
            }
        }
    }

    private void viewMyTicket(){
        List<Ticket> ticketByUser = bookingService.getTicketByUser(userService.getCurrentUser());
        if(ticketByUser.isEmpty()){
            System.out.println("No ticket found");
        }
        else{
            System.out.println("Your Ticket");
            for(Ticket t:ticketByUser){
                System.out.println(t);
            }
        }
    }

    private void cancelTicket(){
        System.out.print("Enter Ticket Id to cancel : ");
        int ticketId = sc.nextInt();
        bookingService.cancelTicket(ticketId,userService.getCurrentUser());
    }
}
