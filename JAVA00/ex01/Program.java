import java.util.Scanner;

public class Program {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int number = sc.nextInt();

        if (number <= 1)
        {
            System.err.println("IllegalArgument");
            System.exit(-1);
        }

        boolean isPrime = true;
        int divisor = 2;
        int iterations = 0;
        while (divisor <= number / divisor)
        {
            iterations++;
            if (number % divisor == 0)
                { isPrime = false; break; }
            divisor++;
        }
        if (isPrime)
            iterations++;
        System.out.println(isPrime + " " + iterations);
        sc.close();
    }
}