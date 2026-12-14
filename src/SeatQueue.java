// Manages seat requests using linked list queue
public class SeatQueue {
    private RequestNode head_;   // points to the front of the queue
    private RequestNode tail_;   // points to the back of the queue
    private int size_;   // keeps track of how many requests are in the queue

    // Starts with an empty queue: both head and tail are null, size is 0
    public SeatQueue() { head_ = tail_ = null; size_ = 0; }

    // Function for quick check to see is the queue empty
    public boolean isEmpty() {
        return head_ == null && tail_ == null;
    }

    // Function to add request to the back of queue in O(1) time
    public void enqueue(SeatRequest request) {
        // Create a new request node
        RequestNode newRequestNode = new RequestNode(request);

        // If queue is empty, the new request node becomes
        // both the head and tail
        if (tail_ == null) {
            head_ = tail_ = newRequestNode;
        } else {
            // Add the new node to the end and change the tail
            tail_.next_ = newRequestNode;
            tail_ = newRequestNode;
        }
        size_++;   // increase the queue size
    }

    // Function to remove and return the
    // head element from the queue in O(1) time
    public SeatRequest dequeue() {
        // If queue is empty
        if (isEmpty()) {
            // return "Seat Queue is empty"
            System.out.println("Seat Queue is empty");
            return null;
        }
        // Store previous head and change head one node after
        SeatRequest removedRequest = head_.seatRequest_;
        head_ = head_.next_;

        // If head become null, then change the tail to null
        if (head_ == null) {
            tail_ = null;
        }
        size_--;   // decrease the queue size
        return removedRequest;
    }

    // Returns the current number of requests in the queue
    public int size() {
        return size_;
    }

    // A function for print the every request
    // in the queue from head to tail
    public void printQueue() {
        // Start from the first node
        RequestNode currentNode = head_;

        // If queue is empty
        if (isEmpty()) {
            // return "SeatQueue is empty"
            System.out.println("SeatQueue is empty");
            return;
        }

        System.out.println("\n Request Queue: ");
        System.out.println("----------------------");
        // The loop until reach the end of the request queue
        while (currentNode != null) {
            System.out.println(currentNode.seatRequest_);
            currentNode = currentNode.next_;   // move current node to the next node
        }
    }

}
