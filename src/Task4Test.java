public class Task4Test {
    public static void main(String[] args) {
        // Creating the main cinema system
        CinemaSystem cinema = new CinemaSystem();

        // Add 10 tickets with mixed showTimes
        System.out.println("\n--- Adding 10 Tickets ---");
        cinema.addTicket(new Ticket(1, "Ali Yilmaz", "Inception", "A12", "18:30"));
        cinema.addTicket(new Ticket(2, "Ayse Demir", "Interstellar", "B04", "21:00"));
        cinema.addTicket(new Ticket(3, "Mehmet Kaya", "Dune", "C15", "09:30"));
        cinema.addTicket(new Ticket(4, "Zeynep Celik", "Oppenheimer", "D08", "14:15"));
        cinema.addTicket(new Ticket(5, "Can Ozturk", "The Matrix", "E21", "18:30"));
        cinema.addTicket(new Ticket(6, "Elif Sahin", "The Dark Knight", "A05", "11:45"));
        cinema.addTicket(new Ticket(7, "Burak Arslan", "Fight Club", "B11", "22:30"));
        cinema.addTicket(new Ticket(8, "Selin Koc", "Se7en", "C03", "16:00"));
        cinema.addTicket(new Ticket(9, "Emre Yildiz", "Pulp Fiction", "D19", "13:00"));
        cinema.addTicket(new Ticket(10, "Deniz Aydin", "Inception", "A13", "18:30"));

        // duplicate ID and already taken seat test
        System.out.println("\n--- Testing Validation Edge Cases ---");
        cinema.addTicket(new Ticket(1, "Same ID Test Person", "Dune", "F01", "15:00"));     // duplicate ID
        cinema.addTicket(new Ticket(11, "Same Seat Test Person", "Inception", "A12", "18:30"));   // seat already taken

        // add 5 seat requests with increasing timestamps
        System.out.println("\n--- Adding 5 Seat Requests ---");
        cinema.addSeatRequest(new SeatRequest(2001, 1000L, "Inception"));
        cinema.addSeatRequest(new SeatRequest(2002, 2000L, "Dune"));
        cinema.addSeatRequest(new SeatRequest(2003, 3000L, "Interstellar"));
        cinema.addSeatRequest(new SeatRequest(2004, 4000L, "Oppenheimer"));
        cinema.addSeatRequest(new SeatRequest(2005, 5000L, "The Matrix"));

        // 2 valid cancellations and 1 invalid cancellation
        System.out.println("\n--- Processing Cancellations ---");
        cinema.addCancellationRecord(new CancellationRecord(2, "Ayse Demir", 6000L));    // valid
        cinema.addCancellationRecord(new CancellationRecord(7, "Burak Arslan", 7000L));  // valid
        cinema.addCancellationRecord(new CancellationRecord(99, "Non-Exist User", 8000L));   // non-existing ID

        // Process 4 waiting customers (1 request will remain in the queue)
        System.out.println("\n--- Processing 4 Waiting Customers ---");
        cinema.processWaitingCustomer();
        cinema.processWaitingCustomer();
        cinema.processWaitingCustomer();
        cinema.processWaitingCustomer();

        // Printing system before sorting tickets
        System.out.println("\n--- SYSTEM STATE BEFORE SORTING ---");
        cinema.printSystemState();

        // Sort tickets by showTime and print system after sorting
        System.out.println("--- SORTING TICKETS BY SHOWTIME ---");
        cinema.sortTicketsByShowTime();

        System.out.println("\n--- SYSTEM STATE AFTER SORTING ---");
        cinema.printSystemState();
    }
}
