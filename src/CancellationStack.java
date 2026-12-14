import java.util.EmptyStackException;

public class CancellationStack {
    private RecordNode top_;   //

    //
    public CancellationStack() { top_ = null; }

    //
    public boolean isEmpty() { return top_ == null; }

    //
    public void push(CancellationRecord record) {
        RecordNode newRecordNode = new RecordNode(record);

        newRecordNode.next_ = top_;
        top_ = newRecordNode;
    }

    //
    public void pop() {
        if (isEmpty()) {
            System.out.println("Cancellation Stack is empty");
        }
    }

}
