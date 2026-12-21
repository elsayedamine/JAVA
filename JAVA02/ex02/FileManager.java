import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.stream.Stream;
import java.util.NoSuchElementException;
import java.util.Scanner;
import java.io.IOException;
import java.nio.file.DirectoryNotEmptyException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;


public class FileManager
{
    private Path cwd;
    private Scanner sc;

    public FileManager(String path)
    {
        this.cwd = Paths.get(path).toAbsolutePath().normalize();
        this.sc = new Scanner(System.in);
    }
    private String size_normaliser(long size)
    {
        String[] units = {"B", "KB", "MB", "GB", "TB"};
        double value = size;
        int i = 0;
        while (value >= 1000)
        {
            i++;
            value /= 1000;
        }
        return String.format("%.1f", value) + " " + units[i];
    }
    private void    ls(String[] cmd) throws InvalidCommandException
    {
        if (cmd.length != 1)
            throw new InvalidCommandException("FileManager: too many arguments");
        try(Stream<Path> entries = Files.list(cwd)) {
            entries.forEach(entry -> {
                try {
                    System.out.println(entry.getFileName() + " " + size_normaliser(Files.size(entry)));
                } catch (IOException e) {
                    System.err.println(e.getMessage());
                }
            });
        } catch (Exception e) { System.err.println(e.getMessage()); }
    }
    private void cd(String[] cmd) throws InvalidCommandException
    {
        if (cmd.length != 2)
            throw new InvalidCommandException("FileManager: format [cd destination]");
        Path destination = cwd.resolve(cmd[1]).normalize();
        if (!Files.exists(destination))
            throw new InvalidCommandException("FileManager: '" + cmd[1] + "' no such directory");
        if (!Files.isDirectory(destination))
            throw new InvalidCommandException("FileManager: '" + cmd[1] + "' is not a directory");
        cwd = destination;
        System.out.println(cwd);
    }
    private void mv(String[] cmd) throws InvalidCommandException, IOException
    {
        if (cmd.length != 3)
            throw new InvalidCommandException("FileManager: format [mv source destination]");
        Path source = cwd.resolve(cmd[1]).normalize();
        Path destination = cwd.resolve(cmd[2]).normalize();
        if (!Files.exists(source))
            throw new InvalidCommandException("FileManager: '" + cmd[1] + "' no such file or directory");
        if (Files.isDirectory(destination))
            destination = destination.resolve(source.getFileName());
        if (source.equals(destination))
            return;

        boolean sourceIsDir = Files.isDirectory(source, LinkOption.NOFOLLOW_LINKS);
        boolean destExists = Files.exists(destination, LinkOption.NOFOLLOW_LINKS);
        boolean destIsDir = Files.isDirectory(destination, LinkOption.NOFOLLOW_LINKS);

        if (sourceIsDir && destExists && !destIsDir) {
            throw new InvalidCommandException(
                "FileManager: cannot overwrite non-directory '" + cmd[2] + "' with directory '" + cmd[1] + "'"
            );
        }

        Path parent = destination.getParent();
        if (parent != null && !Files.exists(parent)) {
            throw new InvalidCommandException(
                "FileManager: cannot move '" + cmd[1] + "' to '" + cmd[2] + "': No such file or directory"
            );
        }

        try {
            Files.move(source, destination, StandardCopyOption.REPLACE_EXISTING);
        } catch (DirectoryNotEmptyException e) {
            throw new InvalidCommandException("FileManager: cannot overwrite '" + cmd[2] + "': Directory not empty");
        }
    }
    public void run()
    {
        System.out.println(cwd);
        while (true)
        {
            System.out.print("~ ");
            try {
                String[] cmd = sc.nextLine().split("\\s+");
                if (cmd[0].equals(Cmd.EXIT.getValue()))
                    break;
                else if (cmd[0].equals(Cmd.LS.getValue()))
                    ls(cmd);
                else if (cmd[0].equals(Cmd.MV.getValue()))
                    mv(cmd);
                else if (cmd[0].equals(Cmd.CD.getValue()))
                    cd(cmd);
                else
                    System.out.println("FileManager: '" + cmd[0] + "' Command not found");
            } catch (NoSuchElementException e) {
                System.out.println();
                break;
            } catch (Exception e) {
                System.err.println(e.getMessage());
            }
        }
    }
    public static void main(String[] args)
    {
        if (args.length != 1)
            return ;
        Path dir = Paths.get(args[0]);
        if (!Files.isDirectory(dir) && !Files.exists(dir)) {
            System.err.println("FileManager: '" + args[0] + "' not found"); return; }
        if (!Files.isDirectory(dir)) {
            System.err.println("FileManager: '" + args[0] + "' is not a directory"); return; }
        
        FileManager manager = new FileManager(args[0]);
        manager.run();
    }
}