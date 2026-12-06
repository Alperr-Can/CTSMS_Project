// Represents a single node in our singly linked list
public class TicketNode {
    Ticket ticketData_;   // holds the actual Ticket object
    TicketNode next_;   // points to the next node in the list (if it's the last one then its point to null)

    // Constructor
    public TicketNode(Ticket ticketData){
        ticketData_ = ticketData;
        next_ = null;
    }

}
