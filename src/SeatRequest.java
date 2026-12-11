// Represents a single seat request from a customer
public class SeatRequest {
    private int customerId_;  // unique ID for each customer
    private long requestTime_;  // timestamp of the request
    private String movieName_;  // name of movie

    // Constructor
    public SeatRequest(int customerId, long requestTime, String movieName) {
        this.customerId_ = customerId;
        this.requestTime_ = requestTime;
        this.movieName_ = movieName;
    }

    // Getters
    public int getCustomerId() { return customerId_; }
    public long getRequestTime() { return requestTime_; }
    public String getMovieName() { return movieName_; }

    // Returns request details
    @Override
    public String toString() {
        return "Seat Request { "
                + "Customer ID: " + customerId_
                + ", Request Time: " + requestTime_
                + ", Movie Name: " + movieName_
                + " }";
    }
}
