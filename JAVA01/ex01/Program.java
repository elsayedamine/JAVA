public class Program
{
    public static void main(String[] args)
    {
        User user1 = new User("John", 1000);
        User user2 = new User("Mike", 500);
        User user3 = new User("Alex", 750);

        System.out.println(user1.getName() + " - ID: " + user1.getId());
        System.out.println(user2.getName() + " - ID: " + user2.getId());
        System.out.println(user3.getName() + " - ID: " + user3.getId());

        UserIdsGenerator gen1 = UserIdsGenerator.getInstance();
        UserIdsGenerator gen2 = UserIdsGenerator.getInstance();
        System.out.println(gen1 == gen2);
    }
}
