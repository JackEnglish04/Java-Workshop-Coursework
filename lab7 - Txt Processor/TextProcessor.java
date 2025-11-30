import java.io.*;
import java.nio.file.*;
import java.util.*;
import java.util.function.Predicate;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class TextProcessor
{
    private final String directoryPath;
    private final List<String> fileNames;
    private final Map<String, Integer> results;

    public TextProcessor(String directory)
    {
        this.directoryPath = directory;
        this.fileNames = new ArrayList<>();
        this.results = new HashMap<>();
    }

    public void findFiles(String directory, String regex)
    {
        File dir = new File(directory);
        if (!dir.exists() || !dir.isDirectory())
        {
            throw new IllegalArgumentException("Invalid directory: " + directory);
        }

        Pattern pattern = Pattern.compile(regex);
        File[] files = dir.listFiles((d, name) -> pattern.matcher(name).matches());
        if (files == null)
        {
            return;
        }

        fileNames.addAll(Arrays.stream(files).map(File::getName).collect(Collectors.toList()));
    }

    public void run(Predicate<String> predicate, String predicateName)
    {
        int count = 0;
        for (String fileName : fileNames)
        {
            Path filePath = Paths.get(directoryPath, fileName);
            count += countMatchingWords(filePath, predicate);
        }

        results.put(predicateName, count);
    }

    private int countMatchingWords(Path filePath, Predicate<String> predicate)
    {
        int count = 0;
        try (BufferedReader reader = Files.newBufferedReader(filePath))
        {
            String line;
            while ((line = reader.readLine()) != null)
            {
                count += Arrays.stream(line.split("\\s+")).filter(predicate).count();
            }
        }
        catch (IOException e)
        {
            System.err.println("Error reading file: " + filePath.getFileName());
        }

        return count;
    }

    public void saveResults(String outputFileName)
    {
        Path outputPath = Paths.get(directoryPath, outputFileName);
        try (BufferedWriter writer = Files.newBufferedWriter(outputPath, StandardOpenOption.CREATE, StandardOpenOption.APPEND))
        {
            results.forEach((key, value) ->
            {
                try
                {
                    writer.write(key + ": " + value);
                    writer.newLine();
                }
                catch (IOException e)
                {
                    System.err.println("Error writing to file: " + outputFileName);
                }
            }
            );
        }
        catch (IOException e)
        {
            System.err.println("Error opening file: " + outputFileName);
        }
    }
}
