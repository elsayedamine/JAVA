public enum Cmd
{
    MV("mv", 2),
    CD("cd", 1),
    LS("ls", 0),
    EXIT("exit", 0);

    private final String value;
    private final int argCount;

    Cmd(String value, int argCount)
    {
        this.value = value;
        this.argCount = argCount;
    }

    public String getValue() { return value; }
    public int getArgCount() { return argCount; }
}