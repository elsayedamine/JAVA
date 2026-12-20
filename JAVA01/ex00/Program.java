public class Program
{
    public static void main(String[] args)
    {
        User user1 = new User("John", 1, 1000);
        User user2 = new User("Mike", 2, 500);

        Transaction transaction1 = new Transaction(
            user2, user1, Transaction.Category.DEBIT, -200
        );

        Transaction transaction2 = new Transaction(
            user2, user1, Transaction.Category.CREDIT, 200
        );

        System.out.println("User 1:");
        System.out.println("ID: " + user1.getId());
        System.out.println("Name: " + user1.getName());
        System.out.println("Balance: " + user1.getBalance());

        System.out.println("\nUser 2:");
        System.out.println("ID: " + user2.getId());
        System.out.println("Name: " + user2.getName());
        System.out.println("Balance: " + user2.getBalance());

        System.out.println("\nTransaction 1:");
        System.out.println("ID: " + transaction1.getId());
        System.out.println("Sender: " + transaction1.getSender().getName());
        System.out.println("Recipient: " + transaction1.getRecipient().getName());
        System.out.println("Category: " + transaction1.getCategory());
        System.out.println("Amount: " + transaction1.getAmount());

        System.out.println("\nTransaction 2:");
        System.out.println("ID: " + transaction2.getId());
        System.out.println("Sender: " + transaction2.getSender().getName());
        System.out.println("Recipient: " + transaction2.getRecipient().getName());
        System.out.println("Category: " + transaction2.getCategory());
        System.out.println("Amount: " + transaction2.getAmount());
    }
}