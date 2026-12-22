// Main manager class that combines TicketList, SeatQueue, and CancellationStack
public class CinemaSystem {
    private TicketList ticketList;               // stores all active tickets
    private SeatQueue seatQueue;                 // holds waiting seat requests (FIFO)
    private CancellationStack cancellationStack; // stores cancellation history (LIFO)

    // Constructor initializes all three data structures as empty
    public CinemaSystem() {
        ticketList = new TicketList();
        seatQueue = new SeatQueue();
        cancellationStack = new CancellationStack();
    }

    // Adds a ticket after checking for duplicate IDs and already taken seats
    public void addTicket(Ticket ticket) {
        // if a ticket with the same ID already exists, then print error message
        if (ticketList.contains(ticket.getTicketId())) {
            System.out.println("Error: Ticket with ID " + ticket.getTicketId() + " already exists.");
            return;
        }
        // if the seat is already booked for that movie and showTime, then print error message
        if (ticketList.isSeatTaken(ticket.getMovieName(), ticket.getShowTime(), ticket.getSeatNumber())) {
            System.out.println("Error: Seat " + ticket.getSeatNumber() + " for '"
                    + ticket.getMovieName() + "' at " + ticket.getShowTime() + " is already taken.");
            return;
        }
        // if both is OK, then add the ticket
        ticketList.addTicket(ticket);
    }

    // adds a new seat request to waiting queue
    public void addSeatRequest(SeatRequest request) {
        seatQueue.enqueue(request);
    }

    // Cancels an active ticket by removing it from the list and pushing the record to the stack
    public void addCancellationRecord(CancellationRecord record) {
        // Check that ticket actually exists before removing it
        if (!ticketList.contains(record.getTicketId())) {
            System.out.println("Error: Cannot cancel. Ticket with ID "
                    + record.getTicketId() + " does not exist.");
            return;
        }
        // Remove the ticket from the active list and save the cancellation in the stack
        ticketList.removeTicket(record.getTicketId());
        cancellationStack.push(record);
    }

    // Processes the customer at the front of the waiting queue (FIFO)
    public SeatRequest processWaitingCustomer() {
        // If no one is waiting, print a message and return null
        if (seatQueue.isEmpty()) {
            System.out.println("No waiting customers to process.");
            return null;
        }
        // Dequeue the first request and print a confirmation message
        SeatRequest processed = seatQueue.dequeue();
        System.out.println("Processed waiting customer: ID " + processed.getCustomerId()
                + " for movie '" + processed.getMovieName() + "'");
        return processed;
    }

    // Sorts all active tickets by their showTime of ascending order
    public void sortTicketsByShowTime() {
        ticketList.sortByShowTime();
    }

    // Prints the current state and size of all three data structures
    public void printSystemState() {
        System.out.println("========================================");
        System.out.println("          CINEMA SYSTEM STATE           ");
        System.out.println("========================================");

        System.out.println("\n[Active Tickets - Count: " + ticketList.size() + "]");
        ticketList.printList();

        System.out.println("\n[Waiting Seat Requests - Count: " + seatQueue.size() + "]");
        seatQueue.printQueue();

        System.out.println("\n[Cancellation History - Count: " + cancellationStack.size() + "]");
        cancellationStack.printStack();

        System.out.println("========================================\n");
    }
}
