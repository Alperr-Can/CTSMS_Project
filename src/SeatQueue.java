// Manages seat requests
public class SeatQueue {
    private RequestNode head;   // front of the queue
    private RequestNode tail;   // back of the queue
    private int size_;   // keeps track of how many requests are in the queue

    // Starts with an empty queue
    public SeatQueue() { head = tail = null; size_ = 0; }

    // Function for quick check to see is the queue empty
    public boolean isEmpty() {
        return head == null && tail == null;
    }

    // Function to add request to the back of queue in O(1) time
    public void enqueue(SeatRequest request) {
        // Create a new request node
        RequestNode newRequestNode = new RequestNode(request);

        // If queue is empty, the new request node becomes
        // both the head and tail
        if (tail == null) {
            head = tail = newRequestNode;
        } else {
            // Add the new node to the end and change the tail
            tail.next = newRequestNode;
            tail = newRequestNode;
        }
        size_++;
    }

    // Function to remove and return the
    // head element from the queue in O(1) time
    public SeatRequest dequeue() {
        // If queue is empty, returns "Seat Queue is empty"
        if (isEmpty()) {
            System.out.println("Seat Queue is empty");
            return null;
        }
        // Store previous head and change head one node after
        SeatRequest removedRequest = head.seatRequest;
        head = head.next;

        // If head become null, then change the tail to null
        if (head == null) {
            tail = null;
        }
        size_--;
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
        RequestNode currentNode = head;

        // If queue is empty returns "SeatQueue is empty"
        if (isEmpty()) {
            System.out.println("SeatQueue is empty");
            return;
        }

        System.out.println("\n Request Queue: ");
        System.out.println("----------------------");
        // The loop until reach the end of the request queue
        while (currentNode != null) {
            System.out.println(currentNode.seatRequest);
            currentNode = currentNode.next;   // move current node to the next node
        }
    }

}
