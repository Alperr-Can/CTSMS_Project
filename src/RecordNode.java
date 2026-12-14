public class RecordNode {
    CancellationRecord cancelRecord_;
    RecordNode next_;

    // Constructor
    public RecordNode(CancellationRecord cancelRecord) {
        cancelRecord_ = cancelRecord;
        next_ = null;
    }
}
