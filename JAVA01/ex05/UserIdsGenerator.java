class UserIdsGenerator
{
    private int lastId;
    private static UserIdsGenerator instance = new UserIdsGenerator();
    private UserIdsGenerator()
    {
        lastId = 0;
    }
    public int generateId() { return ++lastId;} 
    public static UserIdsGenerator getInstance() {return instance;}
}