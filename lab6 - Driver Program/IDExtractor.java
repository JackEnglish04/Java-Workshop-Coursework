import java.util.*;
import java.util.function.*;
import java.util.regex.*;
import java.util.stream.Collectors;

public class IDExtractor
{
    private static final Pattern ID_PATTERN = Pattern.compile("[XBD]00\\d{6}");
    private final List<String> ids = new ArrayList<>();

    public IDExtractor(String input)
    {
        Matcher matcher = ID_PATTERN.matcher(input);
        while (matcher.find())
        {
            ids.add(matcher.group());
        }
    }

    public List<String> getIds()
    {
        return new ArrayList<>(ids);
    }

    public List<String> convertToLocations()
    {
        Function<String, String> formatId = id ->
        {
            String number = id.substring(3);
            return switch (id.charAt(0))
            {
                case 'D' -> "City " + number;
                case 'B' -> "Blanchardstown " + number;
                case 'X' -> "Tallaght " + number;
                default -> id;
            };
        };
        return ids.stream().map(formatId).collect(Collectors.toList());
    }

    public List<String> filterByLocation(String location)
    {
        String target = location.toLowerCase();
        BiPredicate<String, String> matchesLocation = (id, loc) ->
        {
            return (id.startsWith("D") && loc.equals("city")) || (id.startsWith("B") && loc.equals("blanchardstown")) || (id.startsWith("X") && loc.equals("tallaght"));
        };
        
        return ids.stream().filter(id -> matchesLocation.test(id, target)).collect(Collectors.toList());
    }
}
