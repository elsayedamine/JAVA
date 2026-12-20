public class Program
{
    public static void main(String[] args)
    {
        User user1 = new User("John", 1000);
        User user2 = new User("Mike", 500);

        Transaction transaction1 = new Transaction(
            user2, user1, Transaction.Category.DEBIT, -200
        );

        Transaction transaction2 = new Transaction(
            user2, user1, Transaction.Category.CREDIT, 200
        );

        Transaction transaction3 = new Transaction(
            user2, user1, Transaction.Category.DEBIT, -100
        );

        TransactionsList transactions = new TransactionsLinkedList();

        transactions.addTransaction(transaction1);
        transactions.addTransaction(transaction2);
        transactions.addTransaction(transaction3);

        System.out.println("Transactions before removal:");

        for (Transaction transaction : transactions.toArray())
            System.out.println(transaction.getId() + " : " + transaction.getAmount());

        transactions.removeTransaction(transaction2.getId());

        System.out.println("\nTransactions after removal:");

        for (Transaction transaction : transactions.toArray())
            System.out.println(transaction.getId() + " : " + transaction.getAmount());

        System.out.println("\nUser transaction list:");

        user1.getTransactions().addTransaction(transaction1);

        System.out.println(user1.getTransactions().toArray().length);
    }
}