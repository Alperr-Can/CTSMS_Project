// Represents a single node in our linked-list queue
public class RequestNode {
    SeatRequest seatRequest_;   // holds the SeatRequest object
    RequestNode next_;   // points to the next node in the queue

    // Constructor
    public RequestNode (SeatRequest seatRequest) {
        seatRequest_ = seatRequest;
        next_ = null;
    }
}
