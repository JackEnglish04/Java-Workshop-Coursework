import java.util.function.Predicate;

public class Main
{
    private static Predicate<String> getRegExpPredicate(String regex)
    {
        return word -> word.matches(regex);
    }

    public static void main(String[] args)
    {
        String directory = "lab7_text_files";
        TextProcessor processor = new TextProcessor(directory);

        processor.findFiles(directory, "science_.*");
        processor.run(getRegExpPredicate("h.*"), "Words starting with 'h'");
        processor.run(getRegExpPredicate("x.*"), "Words starting with 'x'");
        processor.saveResults("results.txt");
        
        System.out.println("Processing complete. Results saved to results.txt");
    }
}
