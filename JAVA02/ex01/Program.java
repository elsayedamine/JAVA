import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.lang.Math;
import java.util.TreeSet;

public class Program
{
    public static void main(String[] args)
    {
        if (args.length != 2) return;
        Map<String, Integer> frequencyA = new HashMap<>();
        Map<String, Integer> frequencyB = new HashMap<>();
        Set<String> dictionary = new TreeSet<>();

        try (BufferedReader readerA = new BufferedReader(new FileReader(args[0]));
             BufferedReader readerB = new BufferedReader(new FileReader(args[1])))
        {
            while (true)
            {
                String lineA = readerA.readLine();
                String lineB = readerB.readLine();
                if (lineA == null && lineB == null)
                    break;
                String[] wordsA = lineA != null ? lineA.split("[^a-zA-Z]+") : new String[0];
                String[] wordsB = lineB != null ? lineB.split("[^a-zA-Z]+") : new String[0];
                int i = 0, j = 0;
                while (i < wordsA.length || j < wordsB.length)
                {
                    if (i < wordsA.length) frequencyA.put(wordsA[i], frequencyA.getOrDefault(wordsA[i++], 0) + 1);
                    if (j < wordsB.length) frequencyB.put(wordsB[j], frequencyB.getOrDefault(wordsB[j++], 0) + 1);
                }
            }
            dictionary.addAll(frequencyA.keySet());
            dictionary.addAll(frequencyB.keySet());
            try (BufferedWriter out = new BufferedWriter(new FileWriter("dictionary.txt")))
            {
                for (String word: dictionary)
                {
                    out.write(word);
                    out.newLine();
                }
            }
            catch (Exception e) {System.err.println((e.getMessage()));}
        }
        catch (Exception e) {System.err.println((e.getMessage()));}
        double similarity;
        double numerator = 0;
        double denominator = 0;
        double sumA = 0, sumB = 0;
        for (String word : dictionary)
        {
            int a = frequencyA.getOrDefault(word, 0);
            int b = frequencyB.getOrDefault(word, 0);
            numerator += a * b;
            sumA += a * a; 
            sumB += b * b; 
        }
        denominator = Math.sqrt(sumA) * Math.sqrt(sumB);
        similarity = denominator == 0 ? 0 : numerator / denominator;
        System.out.println("Similarity = " + similarity);
    } 
}
