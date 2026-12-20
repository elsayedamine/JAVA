public class TransactionsLinkedList implements TransactionsList
{
    private static class Node
    {
        private Transaction transaction;
        private Node next;

        public Node(Transaction transaction)
        {
            this.transaction = transaction;
            this.next = null;
        }
    }
    private Node head;
    private Node tail;

    public TransactionsLinkedList()
    {
        head = null;
        tail = null;
    }

    public void addTransaction(Transaction transaction)
    {
        Node newNode = new Node(transaction);

        if (head == null)
        {
            head = newNode;
            tail = newNode;
        }
        else
        {
            tail.next = newNode;
            tail = newNode;
        }
    }

    public void removeTransaction(String id)
    {
        Node current = head;
        Node previous = null;

        while (current != null)
        {
            if (current.transaction.getId().equals(id))
            {
                // removing the first node
                if (previous == null)
                    head = current.next;
                else
                    previous.next = current.next;
                // removing the last node
                if (current == tail)
                    tail = previous;
                // in java i need only to loose the refernce of the object
                // to be reclaimed by the garbage collector
                return;
            }
            previous = current;
            current = current.next;
        }
        throw new TransactionNotFoundException("Transaction not found");
    }

    public Transaction[] toArray()
    {
        int size = 0;
        Node current = head;

        while (current != null)
        {
            size++;
            current = current.next;
        }

        Transaction[] transactions = new Transaction[size];
        current = head;

        for (int i = 0; i < size; i++)
        {
            transactions[i] = current.transaction;
            current = current.next;
        }
        return transactions;
    }
}