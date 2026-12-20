import java.util.UUID;

public class TransactionsService
{
    private UsersList users;

    public TransactionsService(UsersList users)
    {
        this.users = users;
    }

    public void addUser(User user)
    {
        users.addUser(user);
    }

    public int getUserBalance(int userId)
    {
        return users.getUserById(userId).getBalance();
    }

    public void performTransfer(int senderId, int recipientId, int amount)
    {
        User sender = users.getUserById(senderId);
        User recipient = users.getUserById(recipientId);

        if (amount <= 0 || sender.getBalance() < amount)
            throw new IllegalTransactionException("Invalid transfer");

        String transactionId = UUID.randomUUID().toString();

        Transaction debit = new Transaction(
            transactionId, recipient, sender, Transaction.Category.DEBIT, -amount
        );

        Transaction credit = new Transaction(
            transactionId, recipient, sender, Transaction.Category.CREDIT, amount
        );

        sender.setBalance(sender.getBalance() - amount);
        recipient.setBalance(recipient.getBalance() + amount);

        sender.getTransactions().addTransaction(debit);
        recipient.getTransactions().addTransaction(credit);
    }

    public Transaction[] getTransfersByUserId(int userId)
    {
        return users.getUserById(userId).getTransactions().toArray();
    }

    public void removeTransaction(String transactionId, int userId)
    {
        users.getUserById(userId).getTransactions().removeTransaction(transactionId);
    }

    public Transaction[] checkTransactions()
    {
        int total = 0;

        for (int i = 0; i < users.getNumberOfUsers(); i++)
            total += users.getUserByIndex(i).getTransactions().toArray().length;

        Transaction[] allTransactions = new Transaction[total];
        int index = 0;

        for (int i = 0; i < users.getNumberOfUsers(); i++)
        {
            Transaction[] current = users.getUserByIndex(i).getTransactions().toArray();

            for (int j = 0; j < current.length; j++)
                allTransactions[index++] = current[j];
        }

        Transaction[] unpaired = new Transaction[total];
        int unpairedCount = 0;

        for (int i = 0; i < total; i++)
        {
            int matches = 0;
            Transaction matchingTransaction = null;

            for (int j = 0; j < total; j++)
            {
                if (allTransactions[i].getId().equals(allTransactions[j].getId()))
                {
                    matches++;
                    if (i != j)
                        matchingTransaction = allTransactions[j];
                }
            }

            if (matches != 2 || matchingTransaction == null ||
                allTransactions[i].getCategory() == matchingTransaction.getCategory())
            {
                unpaired[unpairedCount++] = allTransactions[i];
            }
        }

        Transaction[] result = new Transaction[unpairedCount];

        for (int i = 0; i < unpairedCount; i++)
            result[i] = unpaired[i];

        return result;
    }
}