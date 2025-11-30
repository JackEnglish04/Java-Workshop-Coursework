import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;

public class Dictionary
{
    private Map<String, String> dictionary;

    public Dictionary()
    {
        this.dictionary = new HashMap<>();
    }

    public boolean addEntry(String word, String definition, boolean overwrite)
    {
        if (dictionary.containsKey(word))
        {
            if (overwrite)
            {
                dictionary.put(word, definition);
                return true;
            }
            return true;
        }
        dictionary.put(word, definition);
        return false;
    }

    public Map<String, String> lookup(String word, boolean findSimilar)
    {
        if (!findSimilar)
        {
            return dictionary.containsKey(word) ? Map.of(word, dictionary.get(word)) : Map.of();
        }

        return dictionary.entrySet().stream().filter(entry -> entry.getKey().startsWith(word.substring(0, Math.min(3, word.length())))).collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));
    }

    public void printEntries()
    {
        if (dictionary.isEmpty())
        {
            System.out.println("The dictionary is empty.");
            return;
        }
        System.out.println("Dictionary Entries:");
        dictionary.forEach((word, definition) -> System.out.println(word + ": " + definition));
    }
}
