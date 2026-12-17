// manages the ticket reservations
public class TicketList {
    private TicketNode head;   // first node in the list
    private int size;       // keeps track of how many tickets are currently in the list

    public TicketList() {
        head = null; size = 0;
    }

    // Quick check to see is the list empty or not
    public boolean isEmpty() {
        return head == null;
    }

    // Returns the current number of tickets
    public int size() { return size; }

    // a function for print the every ticket in ticket list
    public void printList() {
        TicketNode currNode = head;   // initializing first node

        // f list is empty, print a message and stop
        if (isEmpty()) {
            System.out.println("List is empty");
            return;
        }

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
        size++;  // increase ticket count
    }

    // a function for deleting the ticket from the ticket list by ID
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
            size--;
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
            size--;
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

    // checks if a spesific ticket exists without printing anything
    public boolean contains(int id) {
        TicketNode currNode = head;  // start from head

        while (currNode != null) {
            if (currNode.ticketData.getTicketId() == id) {
                return true; // found matching ID
            }
            currNode = currNode.next;
        }
        return false; // ID does not exist in the list
    }

    // if the same seat for the same movie and showTime is already booked
    public boolean isSeatTaken(String movieName, String showTime, String seatNumber) {
        // start from the head
        TicketNode currNode = head;
        while (currNode != null) {
            Ticket ticket = currNode.ticketData;
            // Compare all three fields using equalsIgnoreCase to avoid case issues
            if (ticket.getMovieName().equalsIgnoreCase(movieName)
                    && ticket.getShowTime().equalsIgnoreCase(showTime)
                    && ticket.getSeatNumber().equalsIgnoreCase(seatNumber)) {
                return true; // seat is already taken
            }
            currNode = currNode.next;
        }
        return false; // seat is free
    }

    // Sorts the tickets by showTime (24-hour format) using Insertion Sort
    public void sortByShowTime() {
        // If list is empty or has only 1 ticket, it is already sorted
        if (head == null || head.next == null) {
            return;
        }

        TicketNode sortedHead = null; // head of the new sorted chain
        TicketNode currNode = head;   // current node being inserted into the sorted chain

        // Go through every node in the original list
        while (currNode != null) {
            TicketNode nextNode = currNode.next; // save next node before changing currNode's link
            String currTime = currNode.ticketData.getShowTime();

            // Case that sorted chain is empty or currNode has an earlier time than sortedHead
            // "< 0" keeps equal showTimes in their original order
            if (sortedHead == null || currTime.compareTo(sortedHead.ticketData.getShowTime()) < 0) {
                currNode.next = sortedHead;
                sortedHead = currNode;
            } else {
                // Case 2: scan the sorted chain from head to find the right insertion spot
                // Using " <= 0 " places equal showTimes after existing ones to preserve stability
                TicketNode searchNode = sortedHead;
                while (searchNode.next != null &&
                        searchNode.next.ticketData.getShowTime().compareTo(currTime) <= 0) {
                    searchNode = searchNode.next;
                }
                // Link the currNode right after the searchNode
                currNode.next = searchNode.next;
                searchNode.next = currNode;
            }
            // move to the next node in the unsorted part
            currNode = nextNode;
        }
        // replace head with the newly sorted chain
        head = sortedHead;
    }
}
