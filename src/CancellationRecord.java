// Represents a single ticket cancellation record
public class CancellationRecord {
    private int ticketId;   // ID of the canceled ticket
    private String customerName;   // name of the customer who canceled
    private long cancellationTime;   // timestamp of when it was canceled

    // Constructor to set all fields for a record
    public CancellationRecord(int ticketId, String customerName, long cancellationTime) {
        this.ticketId = ticketId;
        this.customerName = customerName;
        this.cancellationTime = cancellationTime;
    }

    // Getters
    public int getTicketId() { return ticketId; }
    public String getCustomerName() { return customerName; }
    public long getCancellationTime() { return cancellationTime; }

    // Returns record details
    @Override
    public String toString() {
        return "Cancellation Record { "
                + "Ticket ID: " + ticketId
                + ", Customer Name: " + customerName
                + ", Cancellation Time: " + cancellationTime
                + " }";
    }
}
