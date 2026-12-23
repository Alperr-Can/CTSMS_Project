// main class to check CancellationStack LIFO behavior, peek, pop, and empty stack edge cases
public class Task3Test {
    public static void main(String[] args) {
        // Create an empty cancellation stack
        CancellationStack stack = new CancellationStack();

        // Pushing 5 sample cancellation records
        stack.push(new CancellationRecord(1, "Ali", 100L));
        stack.push(new CancellationRecord(2, "Veli", 200L));
        stack.push(new CancellationRecord(3, "Ayse", 300L));
        stack.push(new CancellationRecord(4, "Fatma", 400L));
        stack.push(new CancellationRecord(5, "Can", 500L));

        // Print all records from top to bottom
        System.out.println("\nStack Size: " + stack.size());
        System.out.println("Stack: ");
        stack.printStack();

        // This test should show ID 5 without changing the stack size
        System.out.println("\nPeek: " + stack.peek());
        System.out.println("Size after peek: " + stack.size());

        // Testing popping twice: should remove ID 5 then ID 4 (LIFO order)
        System.out.println("\nPop 1: " + stack.pop());
        System.out.println("Pop 2: " + stack.pop());
        System.out.println("\nSize after 2 pops: " + stack.size());
        System.out.println("Stack after 2 pops: "); stack.printStack();

        // Test case on a brand new empty stack
        CancellationStack emptyStack = new CancellationStack();
        System.out.println("\nEmpty stack size: " + emptyStack.size());
        System.out.println("Empty peek: " + emptyStack.peek());
        System.out.println("Empty pop: " + emptyStack.pop());
        emptyStack.printStack();
    }
}