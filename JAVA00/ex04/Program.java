import java.util.Scanner;

public class Program {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        String text = sc.nextLine();
        char[] seq = text.toCharArray();
        int[] occ = new int[65536];
        for (int i = 0; i < seq.length; ++i)
            occ[seq[i]]++;
        int[] maxs = new int[10];
        char[] chars = new char[10];
        for (int i = 0; i < occ.length; ++i)
        {
            if (occ[i] == 0) continue;
            for (int j = 0; j < 10; ++j)
            {
                if (occ[i] > maxs[j] || (occ[i] == maxs[j] && (char)i < chars[j]))
                {
                    for (int k = 9; k > j; --k)
                    {
                        maxs[k] = maxs[k - 1];
                        chars[k] = chars[k - 1];
                    }
                    maxs[j] = occ[i];
                    chars[j] = (char)i;
                    break;
                }
            }
        }
        int max = maxs[0];
        if (max == 0) return;
        for (int i = 10; i >= 1; --i)
        {
            for (int j = 0; j < 10; ++j)
            {
                if (maxs[j] == 0) break;
                int height = (maxs[j] * 10) / max;
                if (height == 0) height = 1;
                if ((height == 10 && i == 10) || (height < 10 && height + 1 == i))
                {
                    if (maxs[j] < 100) System.out.print(" ");
                    if (maxs[j] < 10) System.out.print(" ");
                    System.out.print(maxs[j]);
                }
                else if (height >= i)
                    System.out.print("  #");
                else
                    System.out.print("   ");
                System.out.print(" ");
            }
            System.out.println();
        }
        for (int i = 0; i < 10; ++i)
        {
            if (maxs[i] == 0) break;
            System.out.print("  " + chars[i] + " ");
        }
        System.out.println();
    }
}