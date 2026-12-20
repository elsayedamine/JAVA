
import java.util.Scanner;

public class Menu
{
    private TransactionsService service;
    private boolean devMode;
    private Scanner scanner;

    public Menu(TransactionsService service, boolean devMode)
    {
        this.service = service;
        this.devMode = devMode;
        this.scanner = new Scanner(System.in);
    }

    public void run()
    {
        while (true)
        {
            printMenu();
            if (!scanner.hasNextLine())
                break;
            try
            {
                System.out.print("-> ");
                String input = scanner.nextLine().trim();
                int choice = Integer.parseInt(input);

                if ((devMode && choice == 7) || (!devMode && choice == 5))
                    break;

                switch (choice)
                {
                    case 1:
                        addUser();
                        break;
                    case 2:
                        viewBalance();
                        break;
                    case 3:
                        performTransfer();
                        break;
                    case 4:
                        viewTransactions();
                        break;
                    case 5:
                        if (devMode)
                            removeTransfer();
                        else
                            System.out.println("Invalid command");
                        break;
                    case 6:
                        if (devMode)
                            checkTransfers();
                        else
                            System.out.println("Invalid command");
                        break;
                    default:
                        System.out.println("Invalid command");
                }
            }
            catch (NumberFormatException e)
            {
                System.out.println("Invalid input: enter a number");
            }
            catch (RuntimeException e)
            {
                System.out.println("Error: " + e.getMessage());
            }

            System.out.println("---------------------------------------------------------");
        }
    }

    private void printMenu()
    {
        System.out.println("1. Add a user");
        System.out.println("2. View user balances");
        System.out.println("3. Perform a transfer");
        System.out.println("4. View all transactions for a specific user");

        if (devMode)
        {
            System.out.println("5. DEV - remove a transfer by ID");
            System.out.println("6. DEV - check transfer validity");
            System.out.println("7. Finish execution");
        }
        else
            System.out.println("5. Finish execution");
    }

    private void addUser()
    {
        System.out.println("Enter a user name and a balance");
        System.out.print("-> ");

        String[] input = scanner.nextLine().trim().split("\\s+");

        if (input.length != 2)
            throw new IllegalArgumentException("Expected a name and a balance");

        String name = input[0];
        int balance = Integer.parseInt(input[1]);

        User user = new User(name, balance);
        service.addUser(user);

        System.out.println("User with id = " + user.getId() + " is added");
    }

    private void viewBalance()
    {
        System.out.println("Enter a user ID");
        System.out.print("-> ");

        int userId = Integer.parseInt(scanner.nextLine().trim());

        int balance = service.getUserBalance(userId);
        User user = service.getUserById(userId);

        System.out.println(user.getName() + " - " + balance);
    }

    private void performTransfer()
    {
        System.out.println("Enter a sender ID, a recipient ID, and a transfer amount");
        System.out.print("-> ");

        String[] input = scanner.nextLine().trim().split("\\s+");

        if (input.length != 3)
            throw new IllegalArgumentException("Expected three numbers");

        int senderId = Integer.parseInt(input[0]);
        int recipientId = Integer.parseInt(input[1]);
        int amount = Integer.parseInt(input[2]);

        service.performTransfer(senderId, recipientId, amount);

        System.out.println("The transfer is completed");
    }

    private void viewTransactions()
    {
        System.out.println("Enter a user ID");
        System.out.print("-> ");

        int userId = Integer.parseInt(scanner.nextLine().trim());
        // User user = service.getUserById(userId);

        Transaction[] transactions = service.getTransfersByUserId(userId);

        for (Transaction t : transactions)
        {
            if (t.getCategory() == Transaction.Category.DEBIT)
            {
                User recipient = t.getRecipient();

                System.out.println(
                    "To " + recipient.getName() +
                    "(id = " + recipient.getId() + ") " +
                    t.getAmount() + " with id = " + t.getId()
                );
            }
            else
            {
                User sender = t.getSender();

                System.out.println(
                    "From " + sender.getName() +
                    "(id = " + sender.getId() + ") " +
                    t.getAmount() + " with id = " + t.getId()
                );
            }
        }
    }

    private void removeTransfer()
    {
        System.out.println("Enter a user ID and a transfer ID");
        System.out.print("-> ");

        String[] input = scanner.nextLine().trim().split("\\s+");

        if (input.length != 2)
            throw new IllegalArgumentException("Expected a user ID and a transfer ID");

        int userId = Integer.parseInt(input[0]);
        String transactionId = input[1];

        Transaction[] transactions = service.getTransfersByUserId(userId);
        Transaction target = null;

        for (Transaction t : transactions)
        {
            if (t.getId().equals(transactionId))
            {
                target = t;
                break;
            }
        }

        if (target == null)
            throw new TransactionNotFoundException("Transaction not found");

        String otherUser;
        if (target.getCategory() == Transaction.Category.DEBIT)
            otherUser = "To " + target.getRecipient().getName();
        else
            otherUser = "From " + target.getSender().getName();

        int amount = target.getAmount();
        if (amount < 0) amount = -amount;

        service.removeTransaction(transactionId, userId);

        System.out.println(
            "Transfer " + otherUser + "(id = " +
            (target.getCategory() == Transaction.Category.DEBIT
                ? target.getRecipient().getId()
                : target.getSender().getId()) +
            ") " + amount + " removed"
        );
    }

    private void checkTransfers()
    {
        System.out.println("Check results:");

        Transaction[] unpaired = service.checkTransactions();

        if (unpaired.length == 0)
            System.out.println("No unpaired transactions");

        for (Transaction t : unpaired)
        {
            if (t.getCategory() == Transaction.Category.CREDIT)
            {
                System.out.println(
                    t.getRecipient().getName() + "(id = " +
                    t.getRecipient().getId() +
                    ") has an unacknowledged transfer id = " +
                    t.getId() + " from " +
                    t.getSender().getName() + "(id = " +
                    t.getSender().getId() + ") for " + t.getAmount()
                );
            }
            else
            {
                System.out.println(
                    t.getSender().getName() + "(id = " +
                    t.getSender().getId() +
                    ") has an unacknowledged transfer id = " +
                    t.getId() + " to " +
                    t.getRecipient().getName() + "(id = " +
                    t.getRecipient().getId() + ") for " + (-t.getAmount())
                );
            }
        }
    }
}
