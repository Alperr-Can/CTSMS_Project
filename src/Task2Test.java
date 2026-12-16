// Test class to check SeatQueue FIFO behavior, size tracking, and empty queue edge case
public class Task2Test {
    public static void main(String[] args) {
        // Createing an empty seat queue
        SeatQueue queue = new SeatQueue();

        // Adding 8 sample seat requests to the queue
        queue.enqueue(new SeatRequest(1001, 1000L, "Inception"));
        queue.enqueue(new SeatRequest(1002, 2000L, "Interstellar"));
        queue.enqueue(new SeatRequest(1003, 3000L, "The Dark Knight"));
        queue.enqueue(new SeatRequest(1004, 4000L, "The Matrix"));
        queue.enqueue(new SeatRequest(1005, 5000L, "Fight Club"));
        queue.enqueue(new SeatRequest(1006, 6000L, "Pulp Fiction"));
        queue.enqueue(new SeatRequest(1007, 7000L, "Se7en"));
        queue.enqueue(new SeatRequest(1008, 8000L, "Dune"));
        queue.printQueue();
        System.out.println();

        // Dequeue 3 requests to test FIFO order (1001, 1002, 1003 should leave first)
        System.out.println("Dequeued: " + queue.dequeue());
        System.out.println("Dequeued: " + queue.dequeue());
        System.out.println("Dequeued: " + queue.dequeue());
        queue.printQueue();
        System.out.println();

        // to check remaining queue size
        System.out.println("Queue size: " + queue.size());
        System.out.println();

        // Test case: trying to dequeue from a brand new empty queue
        SeatQueue emptyQueue = new SeatQueue();
        System.out.println("Empty queue dequeue: " + emptyQueue.dequeue());
    }
}