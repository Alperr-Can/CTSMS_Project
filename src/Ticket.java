// Represents a single movie ticket and holds all reservation info
public class Ticket {
    private int ticketId_;   // unique ID for each ticket
    private String customerName_;   // name of the person who bought the ticket
    private String movieName_;   // name of the movie
    private String seatNumber_;   // seat code like "A21"
    private String showTime_;   // 24-hour format time like "18:30"

    // Constructor
    public Ticket(int ticketId, String customerName, String movieName, String seatNumber, String showTime){
        this.ticketId_ = ticketId;
        this.customerName_ = customerName;
        this.movieName_ = movieName;
        this.seatNumber_ = seatNumber;
        this.showTime_ = showTime;
    }

    // Getters
    public int getTicketId(){
        return this.ticketId_;
    }
    public String getCustomerName(){
        return this.customerName_;
    }
    public String getMovieName(){
        return this.movieName_;
    }
    public String getSeatNumber(){
        return this.seatNumber_;
    }
    public String getShowTime(){
        return this.showTime_;
    }

    @Override
    public String toString() {
        return "Ticket { " +
                "Ticket ID: " + ticketId_ +
                ", Customer Name: '" + customerName_ + '\'' +
                ", Movie Name: '" + movieName_ + '\'' +
                ", Seat Number: '" + seatNumber_ + '\'' +
                ", Movie Time: '" + showTime_ + '\'' +
                " }";
    }
}
