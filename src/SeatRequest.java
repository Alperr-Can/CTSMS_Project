// Represents a single seat request from a customer
public class SeatRequest {
    private int customerId;  // unique ID for each customer
    private long requestTime;  // timestamp of the request
    private String movieName;  // name of movie

    // Constructor
    public SeatRequest(int customerId, long requestTime, String movieName) {
        this.customerId = customerId;
        this.requestTime = requestTime;
        this.movieName = movieName;
    }

    // Getters
    public int getCustomerId() { return customerId; }
    public long getRequestTime() { return requestTime; }
    public String getMovieName() { return movieName; }

    // Returns request details
    @Override
    public String toString() {
        return "Seat Request { "
                + "Customer ID: " + customerId
                + ", Request Time: " + requestTime
                + ", Movie Name: " + movieName
                + " }";
    }
}
