// Represents a single node
public class RecordNode {
    CancellationRecord cancelRecord_;  // holds the actual CancellationRecord object
    RecordNode next_;   // points to the node below it in the stack

    // Constructor to wrap a record in a node and set next to null
    public RecordNode(CancellationRecord cancelRecord) {
        cancelRecord_ = cancelRecord;
        next_ = null;
    }
}
