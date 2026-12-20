class User
{
    private int uuid;
    private String name;
    private int balance;

    public User(String name, int balance)
    {
        this.name = name;
        this.uuid = UserIdsGenerator.getInstance().generateId();
        setBalance(balance);
    }

    public String getName() { return name;}
    public int getBalance() { return balance;}
    public int getId() { return uuid;}

    public void setName(String name) { this.name = name;}
    public void setBalance(int balance)
    {
        if (balance >= 0)
            this.balance = balance;
    }
}