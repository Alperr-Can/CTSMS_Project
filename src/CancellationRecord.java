public class CancellationRecord {
    private int ticketId_;
    private String customerName_;
    private long cancellationTime_;

    // Constructor
    public CancellationRecord(int ticketId, String customerName, long cancellationTime) {
        ticketId_ = ticketId;
        customerName_ = customerName;
        cancellationTime_ = cancellationTime;
    }

    // Getters
    public int getTicketId_() { return ticketId_; }
    public String getCustomerName_() { return customerName_; }
    public long getCancellationTime_() { return cancellationTime_; }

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
