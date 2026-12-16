// Manages ticket cancellations
public class CancellationStack {
    private RecordNode top;   // points to the top node of the stack
    private int size;   // keeps track of how many records are in the stack

    // empty stack constructor
    public CancellationStack() { top = null; size = 0; }

    // A function to check to see if the stack is empty or not
    public boolean isEmpty() { return top == null; }

    // Pushes a new cancellation record to the top of the stack in O(1) time
    public void push(CancellationRecord record) {
        RecordNode newRecordNode = new RecordNode(record);   // create a new node

        // No need for a separate empty check here: if the stack is empty, top is already null,
        // so setting next to top just sets it to null and makes the new node the top anyway

        newRecordNode.next = top;   // link new node to the old top
        top = newRecordNode;   // make the new node the new top

        size++;
    }

    // Removes and returns the top record from the stack in O(1) time
    public CancellationRecord pop() {
        // Check if stack is empty or not
        if (isEmpty()) {
            // print "Cancellation Stack is empty" and return null
            System.out.println("Cancellation Stack is empty");
            return null;
        }
        // Save the top record and move top down to the next node
        CancellationRecord tempRecord = top.cancelRecord;
        top = top.next;

        size--;
        return tempRecord;
    }

    // Returns the top record without removing anything
    public CancellationRecord peek() {

        // Check if stack is empty first, returns
        // "Cancellation Stack is empty" and null,
        // if there is nothing on top
        if (isEmpty()) {
            System.out.println("Cancellation Stack is empty");
            return null;
        }
        // just return the top data, stack is not going to be change
        return top.cancelRecord;
    }

    // Prints all records in the stack from top to bottom
    public void printStack() {
        RecordNode currNode = top;   // start from the top node

        // If stack is empty, print a message and stop
        if (currNode == null) {
            System.out.println("Cancellation Stack is empty");
            return;
        }

        System.out.println("\n Cancellation Record: ");
        System.out.println("------------------------------");
        // Loop through the stack until we reach the bottom
        while (currNode != null) {
            System.out.println(currNode.cancelRecord);
            currNode = currNode.next;
        }
    }

    public int size() { return size; }
}
