// Manages the ticket reservations using a singly linked list
public class TicketList {
    private TicketNode head;   // points to the first node in the list

    public TicketList() {
        head = null;
    }

    // Quick check to see is the list empty or not
    public boolean isEmpty() {
        return head == null;
    }

    // a function for print the every ticket in ticket list
    public void printList() {
        TicketNode currNode = head;   // starting from the first node

        System.out.println("\n  Ticket List: ");
        System.out.println("----------------");
        // The loop until we reach the end of the list
        while (currNode != null) {
            System.out.println(currNode.ticketData_);
            currNode = currNode.next_;   // moving to the next node
        }
    }

    // a Function for add a Ticket at the beginning of the Ticket List
    public void addTicket(Ticket newTicketData) {
        // creating a new node which is new ticket
        TicketNode newNode = new TicketNode(newTicketData);

        newNode.next_ = head;   // link the new node to the old first node
        head = newNode;       // making the new node the new head
    }

    // a function for deleting the ticket from the ticket list
    public void removeTicket(int id) {
        // The case where the ticket list is empty
        if (isEmpty()) {
            System.out.println("Ticket List is Empty");
            System.out.println("Ticket with ID " + id + " not found");
            return;
        }

        TicketNode currNode = head, prev = null;

        // The case where the head node holds the ticket ID that have to be deleted
        if (currNode != null && currNode.ticketData_.getTicketId() == id) {
            head = currNode.next_;   // moving head to the second node, dropping the first one
            System.out.println(currNode.ticketData_ + " deleted successfully");
            return;
        }

        // The case where search through the list until we find the ID or reach to the end
        while (currNode != null && currNode.ticketData_.getTicketId() != id) {
            prev = currNode;   // saving current node as previous
            currNode = currNode.next_;   // moving forward to the next node
        }

        if (currNode != null) {
            prev.next_ = currNode.next_;
            System.out.println(currNode.ticketData_ + " deleted successfully");
        } else {
            // Reaching to the end without finding the ID
            System.out.println("Ticket with ID " + id + " not found");
        }

    }

    // a function for finding the ticket in the ticket list
    public Ticket findTicket(int id) {
        TicketNode currNode = head;   // starting the searching from the head

        // Checking each node one by one until the end
        while (currNode != null) {
            if (currNode.ticketData_.getTicketId() == id) {
                System.out.println(currNode.ticketData_ + " found successfully");
                return currNode.ticketData_;   // If ID matches return the ticket
            }
            currNode = currNode.next_;   // Moving to the next node
        }
        // ID is not in the list
        System.out.println("Ticket with ID " + id + " not found");
        return null;
    }
}
