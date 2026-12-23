// Represents a single movie ticket and holds all reservation info
public class Ticket {
    private int ticketId;   // unique ID for each ticket
    private String costumerName;   // name of the person who bought the ticket
    private String movieName;   // name of the movie
    private String seatNumber;   // seat code like "A21"
    private String showTime;   // 24-hour format time like "18:30"

    // Constructor
    public Ticket(int ticketId, String customerName, String movieName, String seatNumber, String showTime){
        this.ticketId = ticketId;
        this.costumerName = customerName;
        this.movieName = movieName;
        this.seatNumber = seatNumber;
        this.showTime = showTime;
    }

    // Getters
    public int getTicketId(){
        return this.ticketId;
    }
    public String getCustomerName(){
        return this.costumerName;
    }
    public String getMovieName(){
        return this.movieName;
    }
    public String getSeatNumber(){
        return this.seatNumber;
    }
    public String getShowTime(){
        return this.showTime;
    }

    @Override
    public String toString() {
        return "Ticket { " +
                "Ticket ID: " + ticketId +
                ", Customer Name: '" + costumerName + '\'' +
                ", Movie Name: '" + movieName + '\'' +
                ", Seat Number: '" + seatNumber + '\'' +
                ", Movie Time: '" + showTime + '\'' +
                " }";
    }
}
