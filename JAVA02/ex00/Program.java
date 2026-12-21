import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Program
{
    public static void main(String[] args)
    {
        Map<String, byte[]> signatures = new HashMap<>();
        try(InputStream input = new FileInputStream("signatures.txt"))
        {
            try(BufferedReader reader = new BufferedReader(new InputStreamReader(input)))
            {
                String line;
                while ((line = reader.readLine()) != null)
                {
                    String[] parts = line.split(",");
                    if (parts.length != 2)
                        continue;
                    String[] bytes = parts[1].trim().split("\\s+");
                    byte[] bs = new byte[bytes.length];
                    int i = 0;
                    for (String b : bytes)
                        bs[i++] = (byte)Integer.parseInt(b, 16);
                    signatures.put(parts[0].trim(), bs);
                }
            }
        }
        catch (Exception e)
        {
            System.err.println(e.getMessage());
            return;
        }
        int maxLength = 0;
        for (byte[] sig : signatures.values())
            if (sig.length > maxLength)
                maxLength = sig.length;
        List<String> results = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        while (true)
        {
            String line = sc.nextLine();
            if (line.equals("42"))
                break;
            try(InputStream file = new FileInputStream(line))
            {
                byte[] buffer = new byte[maxLength];
                int bytesRead = file.read(buffer);
                String detected = null;
                for (Map.Entry<String, byte[]> entry : signatures.entrySet())
                {
                    byte[] sig = entry.getValue();
                    if (bytesRead >= sig.length && Arrays.equals(sig, Arrays.copyOf(buffer, sig.length)))
                    {
                        detected = entry.getKey();
                        break;
                    }
                }
                if (detected != null)
                {
                    results.add(detected);
                    System.out.println("PROCESSED");
                }
            }
            catch (Exception e)
            {
                System.err.println(e.getMessage());
            }

        }
        sc.close();
        try(OutputStream out = new FileOutputStream("result.txt"))
        {
            for (String result : results)
            {
                out.write(result.getBytes());
                out.write('\n');
            }
        }
        catch (Exception e)
        {
            System.err.println(e.getMessage());
        }
    }
}