// Manages ticket cancellations
public class CancellationStack {
    private RecordNode top_;   // points to the top node of the stack
    private int size_;   // keeps track of how many records are in the stack

    // An empty stack constructor
    public CancellationStack() { top_ = null; size_ = 0; }

    // A function to check to see if the stack is empty or not
    public boolean isEmpty() { return top_ == null; }

    // Pushes a new cancellation record to the top of the stack in O(1) time
    public void push(CancellationRecord record) {
        RecordNode newRecordNode = new RecordNode(record);   // create a new node

        // No need for a separate empty check here: if the stack is empty, top_ is already null,
        // so setting next_ to top_ just sets it to null and makes the new node the top anyway

        newRecordNode.next_ = top_;   // link new node to the old top
        top_ = newRecordNode;   // make the new node the new top

        size_++;
    }

    // Removes and returns the top record from the stack in O(1) time
    public CancellationRecord pop() {
        // Check if stack is empty or not
        if (isEmpty()) {
            // Print "Cancellation Stack is empty" and return null
            System.out.println("Cancellation Stack is empty");
            return null;
        }
        // Save the top record and move top_ down to the next node
        CancellationRecord tempRecord = top_.cancelRecord_;
        top_ = top_.next_;

        size_--;   // decrease stack size
        return tempRecord;
    }

    // Returns the top record without removing anything
    public CancellationRecord peek() {

        // Check if stack is empty first
        if (isEmpty()) {
            // return "Cancellation Stack is empty" and null, if there is nothing on top
            System.out.println("Cancellation Stack is empty");
            return null;
        }
        // just return the top data, stack is not going to be change
        return top_.cancelRecord_;
    }

    // Prints all records in the stack from top to bottom
    public void printStack() {
        RecordNode currNode = top_;   // start from the top node

        // If stack is empty, print a message and stop
        if (currNode == null) {
            System.out.println("Cancellation Stack is empty");
            return;
        }

        System.out.println("\n Cancellation Record: ");
        System.out.println("------------------------------");
        // Loop through the stack until we hit the bottom (null)
        while (currNode != null) {
            System.out.println(currNode.cancelRecord_);
            currNode = currNode.next_;
        }
    }

    // Returns the current number of records in the stack
    public int size() { return size_; }
}
