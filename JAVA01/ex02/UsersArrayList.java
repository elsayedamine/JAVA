import java.util.Arrays;

class UsersArrayList implements UsersList
{
    private User[] users;
    private int size;

    public UsersArrayList() 
    {
        users = new User[10];
        size = 0;
    }
    public void addUser(User user)
    {
        if (size == users.length)
            users = Arrays.copyOf(users, users.length + users.length / 2);
        users[size] = user;
        ++size;
    }
    public User getUserById(int id)
    {
        for (int i = 0; i < users.length; ++i)
            if (users[i] != null && users[i].getId() == id)
                return users[i];
        throw new UserNotFoundException("User not found");
    }
    public User getUserByIndex(int index)
    {
        if (index < 0 || index >= size)
            throw new IndexOutOfBoundsException("Invalid index");
        return users[index];
    }
    public int getNumberOfUsers() { return size; }
}

