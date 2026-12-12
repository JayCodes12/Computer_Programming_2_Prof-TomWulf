import java.io.*;
import java.util.*;

public class TagProcessor
{
    private TreeSet<String> stopWords;
    private TreeMap<String, Integer> wordFrequency;

    public TagProcessor()
    {
        stopWords = new TreeSet<>();
        wordFrequency = new TreeMap<>();
    }

    public void loadStopWords(File stopWordFile) throws IOException
    {
        stopWords.clear();

        Scanner input = new Scanner(stopWordFile);

        while (input.hasNextLine())
        {
            String word = input.nextLine().trim().toLowerCase();
            stopWords.add(word);
        }

        input.close();
    }

    public void processFile(File textFile) throws IOException
    {
        wordFrequency.clear();

        Scanner input = new Scanner(textFile);

        while (input.hasNext())
        {
            String word = input.next();

            word = word.replaceAll("[^a-zA-Z]", "");
            word = word.toLowerCase();

            if (word.length() > 0 && !stopWords.contains(word))
            {
                if (wordFrequency.containsKey(word))
                {
                    int count = wordFrequency.get(word);
                    wordFrequency.put(word, count + 1);
                }
                else
                {
                    wordFrequency.put(word, 1);
                }
            }
        }

        input.close();
    }

    public String getTagResults()
    {
        StringBuilder results = new StringBuilder();

        for (String word : wordFrequency.keySet())
        {
            results.append(word);
            results.append(" : ");
            results.append(wordFrequency.get(word));
            results.append("\n");
        }

        return results.toString();
    }

    public void saveResults(File outputFile) throws IOException
    {
        PrintWriter writer = new PrintWriter(outputFile);

        writer.print(getTagResults());

        writer.close();
    }
}