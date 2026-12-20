import java.util.UUID;

class Transaction
{
    public enum Category
    {
        DEBIT,
        CREDIT
    }

    private String uuid;
    private User recipient;
    private User sender;
    private Category category;
    private int amount;

    public Transaction(User recipient, User sender, Category category, int amount)
    {
        this(UUID.randomUUID().toString(), recipient, sender, category, amount);
    }

    public Transaction(String uuid, User recipient, User sender, Category category, int amount)
    {
        this.uuid = uuid;
        this.recipient = recipient;
        this.sender = sender;
        this.category = category;
        setAmount(amount);
    }

    public String getId() { return uuid;}
    public User getRecipient() { return recipient;}
    public User getSender() { return sender;}
    public Category getCategory() { return category;}
    public int getAmount() { return amount;}

    public void setAmount(int amount)
    {
        if (category == Category.DEBIT && amount < 0)
            this.amount = amount;
        else if (category == Category.CREDIT && amount > 0)
            this.amount = amount;
    }
}