// Represents a single ticket cancellation record
public class CancellationRecord {
    private int ticketId_;   // ID of the canceled ticket
    private String customerName_;   // name of the customer who canceled
    private long cancellationTime_;   // timestamp of when it was canceled

    // Constructor to set all fields for a record
    public CancellationRecord(int ticketId, String customerName, long cancellationTime) {
        ticketId_ = ticketId;
        customerName_ = customerName;
        cancellationTime_ = cancellationTime;
    }

    // Getters
    public int getTicketId() { return ticketId_; }
    public String getCustomerName() { return customerName_; }
    public long getCancellationTime() { return cancellationTime_; }

    // Returns record details
    @Override
    public String toString() {
        return "Cancellation Record { "
                + "Ticket ID: " + ticketId_
                + ", Customer Name: " + customerName_
                + ", Cancellation Time: " + cancellationTime_
                + " }";
    }
}
