// Represents a single node in our linked-list queue
public class RequestNode {
    SeatRequest seatRequest;   // holds the SeatRequest object
    RequestNode next;   // points to the next node in the queue

    // Constructor
    public RequestNode (SeatRequest seatRequest) {
        this.seatRequest = seatRequest;
        next = null;
    }
}
