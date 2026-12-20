public class Program
{
    public static void main(String[] args)
    {
        UsersList users = new UsersArrayList();

        for (int i = 1; i <= 12; i++)
            users.addUser(new User("User" + i, i * 100));

        System.out.println("Number of users: " + users.getNumberOfUsers());

        System.out.println("\nUser at index 3:");
        System.out.println("ID: " + users.getUserByIndex(3).getId());
        System.out.println("Name: " + users.getUserByIndex(3).getName());
        System.out.println("Balance: " + users.getUserByIndex(3).getBalance());

        System.out.println("\nUser with ID 8:");
        System.out.println("Name: " + users.getUserById(8).getName());

        System.out.println("\nAll users:");

        for (int i = 0; i < users.getNumberOfUsers(); i++)
        {
            User user = users.getUserByIndex(i);

            System.out.println(
                user.getId() + " | " +
                user.getName() + " | " +
                user.getBalance()
            );
        }

        System.out.println("\nTesting missing ID:");

        try
        {
            users.getUserById(999);
        }
        catch (UserNotFoundException e)
        {
            System.out.println(e.getMessage());
        }
    }
}