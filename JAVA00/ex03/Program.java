import java.util.Scanner;

public class Program {
    public static void main()
    {
        Scanner sc = new Scanner(System.in);
        long grades = 0;
        while (true)
        {
            String label = sc.next();
            if (label.equals("42"))
                break;
            int week = sc.nextInt();
            int min = 9;
            for (int i = 0; i < 5; ++i)
            {
                int grade = sc.nextInt();
                if (min > grade) min = grade;
            }
            int mult = 1;
            for (int i = 1; i < week; i++) mult *= 10; 
            grades += min * mult;
        }
        int week = 1;
        while (grades != 0)
        {
            long ming = grades % 10;
            grades /= 10;
            System.out.print("week " + week++ + " ");
            for (int i = 0; i < ming; i++) System.out.print("=");
            System.out.println(">");
        }
    }
}