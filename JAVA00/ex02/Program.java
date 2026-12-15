import java.util.Scanner;

public class Program {
    public static void main()
    {
        Scanner sc = new Scanner(System.in);
        int count = 0;
        while (true)
        {
            int number = sc.nextInt();
            if (number == 42)
                break;
            int sum = 0;
            while (number != 0)
            {
                sum += number % 10;
                number /= 10;
            }
            boolean isPrime = true;
            int divisor = 2;
            while (divisor <= sum / divisor)
            {
                if (sum % divisor == 0)
                    { isPrime = false; break; }
                divisor++;
            }
            if (isPrime)
                count++;
        }
        System.out.println("Count of coffee-request : " + count);
        sc.close();
    }
}