
import java.util.Scanner;

public class Program {
    public static void main()
    {
        Scanner sc = new Scanner(System.in);

        String[] students = new String[10];
        int studentCount = 0;

        // Stage 1: Students
        while (true)
        {
            String name = sc.next();
            if (name.equals("."))
                break;
            students[studentCount++] = name;
        }

        // Stage 2: Weekly timetable
        int[] classHours = new int[10];
        String[] classDays = new String[10];
        int classCount = 0;

        while (true)
        {
	    String input = sc.next();
            if (input.equals("."))
                break;
	    classHours[classCount] = 0;
	    for (int i = 0; i < input.length(); i++)
        	classHours[classCount] = classHours[classCount] * 1 + input.charAt(i) - '0';
    	    classDays[classCount] = sc.next();
            classCount++;
        }

        // Generate all class occurrences in September 2020
        int[] occurrenceHours = new int[50];
        int[] occurrenceDates = new int[50];
        String[] occurrenceDays = new String[50];
        int occurrenceCount = 0;

        for (int day = 1; day <= 30; day++)
        {
            int weekday = day % 7;

            for (int i = 0; i < classCount; i++)
            {
                int classWeekday = -1;

                if (classDays[i].equals("MO")) classWeekday = 0;
                if (classDays[i].equals("TU")) classWeekday = 1;
                if (classDays[i].equals("WE")) classWeekday = 2;
                if (classDays[i].equals("TH")) classWeekday = 3;
                if (classDays[i].equals("FR")) classWeekday = 4;

                if (weekday == classWeekday)
                {
                    occurrenceHours[occurrenceCount] = classHours[i];
                    occurrenceDates[occurrenceCount] = day;
                    occurrenceDays[occurrenceCount] = classDays[i];
                    occurrenceCount++;
                }
            }
        }

        // Stage 3: Attendance
        int[][] attendance = new int[10][50];

        while (true)
        {
            String name = sc.next();
            if (name.equals("."))
                break;

            int hour = sc.nextInt();
            int date = sc.nextInt();
            String status = sc.next();

            int studentIndex = -1;
            for (int i = 0; i < studentCount; i++)
            {
                if (students[i].equals(name))
                {
                    studentIndex = i;
                    break;
                }
            }

            for (int i = 0; i < occurrenceCount; i++)
            {
                if (occurrenceHours[i] == hour &&
                    occurrenceDates[i] == date)
                {
                    attendance[studentIndex][i] =
                        status.equals("HERE") ? 1 : -1;
                    break;
                }
            }
        }

        // Display timetable header
        for (int i = 0; i < 10; i++)
            System.out.print(" ");

        for (int i = 0; i < occurrenceCount; i++)
        {
            String label = occurrenceHours[i] + ":00 "
                         + occurrenceDays[i] + " "
                         + occurrenceDates[i];

            for (int j = label.length(); j < 10; j++)
                System.out.print(" ");

            System.out.print(label + "|");
        }
        System.out.println();

        // Display attendance
        for (int i = 0; i < studentCount; i++)
        {
            System.out.print(students[i]);

            for (int j = students[i].length(); j < 10; j++)
                System.out.print(" ");

            System.out.print("|");

            for (int j = 0; j < occurrenceCount; j++)
            {
                String value = "";

                if (attendance[i][j] == 1)
                    value = "1";
                else if (attendance[i][j] == -1)
                    value = "-1";

                for (int k = value.length(); k < 10; k++)
                    System.out.print(" ");

                System.out.print(value + "|");
            }
            System.out.println();
        }

        sc.close();
    }
}
