// manages the ticket reservations
public class TicketList {
    private TicketNode head;   // first node in the list

    public TicketList() {
        head = null;
    }

    // Quick check to see is the list empty or not
    public boolean isEmpty() {
        return head == null;
    }

    // a function for print the every ticket in ticket list
    public void printList() {
        TicketNode currNode = head;   // initializing first node

        System.out.println("\n  Ticket List: ");
        System.out.println("----------------");
        // The loop until we reach the end of the list
        while (currNode != null) {
            System.out.println(currNode.ticketData);
            currNode = currNode.next;   // moving to the next node
        }
    }

    // a Function for add a Ticket at the beginning of the Ticket List
    public void addTicket(Ticket newTicketData) {
        // creating a new node which is new ticket
        TicketNode newNode = new TicketNode(newTicketData);

        newNode.next = head;   // link the new node to the old first node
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
        if (currNode != null && currNode.ticketData.getTicketId() == id) {
            head = currNode.next;   // moving head to the second node, dropping the first one
            System.out.println(currNode.ticketData + " deleted successfully");
            return;
        }

        // The case where search through the list until we find the ID or reach to the end
        while (currNode != null && currNode.ticketData.getTicketId() != id) {
            prev = currNode;   // saving current node as previous
            currNode = currNode.next;   // moving forward to the next node
        }

        if (currNode != null) {
            prev.next = currNode.next;
            System.out.println(currNode.ticketData + " deleted successfully");
        } else {
            // Reaching to the end without finding the ID
            System.out.println("Ticket with ID " + id + " not founded");
        }

    }

    // a function for finding the ticket in the ticket list
    public Ticket findTicket(int id) {
        TicketNode currNode = head;   // starting the searching from the head

        // Checking each node one by one until the end
        while (currNode != null) {
            if (currNode.ticketData.getTicketId() == id) {
                System.out.println(currNode.ticketData + " found successfully");
                return currNode.ticketData;   // If ID matches return the ticket
            }
            currNode = currNode.next;   // Moving to the next node
        }
        // ID is not in the list
        System.out.println("Ticket with ID " + id + " not found");
        return null;
    }
}
