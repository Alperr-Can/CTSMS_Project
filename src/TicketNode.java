// Represents a single node in our singly linked list
public class TicketNode {
    Ticket ticketData;   // holds the actual Ticket object
    TicketNode next;   // points to the next node in the list

    // Constructor
    public TicketNode(Ticket ticketData){
        this.ticketData = ticketData;
        next = null;
    }

}
