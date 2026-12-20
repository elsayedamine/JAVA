public class Program
{
    public static void main(String[] args)
    {
        boolean devMode = false;

        if (args.length > 0 && args[0].equals("--profile=dev"))
            devMode = true;

        UsersList users = new UsersArrayList();
        TransactionsService service = new TransactionsService(users);

        Menu menu = new Menu(service, devMode);
        menu.run();
    }
}