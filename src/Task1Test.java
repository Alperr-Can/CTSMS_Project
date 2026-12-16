// test class to test all ticket list operations and edge cases
public class Task1Test {
    public static void main(String[] args) {
        // Creating a empty ticket list
        TicketList list = new TicketList();

        // Adding 5 sample tickets to ticket list
        list.addTicket(new Ticket(1, "Ali Yilmaz", "Inception", "A12", "18:30"));
        list.addTicket(new Ticket(2, "Ayse Demir", "Interstellar", "B04", "20:00"));
        list.addTicket(new Ticket(3, "Mehmet Kaya", "The Dark Knight", "C15", "21:15"));
        list.addTicket(new Ticket(4, "Zeynep Celik", "Dune", "D08", "19:45"));
        list.addTicket(new Ticket(5, "Can Ozturk", "Oppenheimer", "E21", "17:00"));
        list.printList();

        // Test deleting tickets from ticket list
        System.out.println("\nDeleting ticket 5 and ticket 3: ");
        list.removeTicket(5);
        list.removeTicket(3);
        list.printList();   // printing the ticket list

        // Test deleting tickets from ticket list
        System.out.println("\nDeleting ticket 1 and ticket 6: ");
        list.removeTicket(1);
        list.removeTicket(6);   // trying to get "not found" error
        list.printList();

        // Test finding tickets in ticket list
        System.out.println("\nFinding ticket 4 and ticket 7: ");
        list.findTicket(4);
        list.findTicket(7);   // trying to get "not found" error
        list.printList();

        // Test deleting the remaining tickets from ticket list
        System.out.println("\nDeleting ticket 2 and ticket 4: ");
        list.removeTicket(2);
        list.removeTicket(4);
        list.printList();   // printing the empty ticket list

        System.out.println("\nDeleting ticket 3: ");
        list.removeTicket(3);   // trying to get "Ticket list is empty" error
        list.printList();   // printing the empty ticket list again



    }
}
