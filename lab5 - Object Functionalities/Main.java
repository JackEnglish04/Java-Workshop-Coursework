import java.util.*;

public class Main
{
    public static void main(String[] args)
    {
        System.out.println("\nObjectContainer:\n");

        int[] wholeNums = { 1, 2, 2, 1, 1, 3, 3, 3 };

        List<ObjectContainer<Integer>> containerList = new ArrayList<>();
        for (int num : wholeNums)
        {
            containerList.add(new ObjectContainer<>(num));
        }

        System.out.println("List of ObjectContainers:");
        for (ObjectContainer<Integer> container : containerList)
        {
            System.out.print(container.get() + " ");
        }
        System.out.println();

        Set<ObjectContainer<Integer>> containerSet = new HashSet<>(containerList);

        System.out.println("Set of ObjectContainers:");
        for (ObjectContainer<Integer> container : containerSet)
        {
            System.out.print(container.get() + " ");
        }



        System.out.println("\n\n\nDictionary:\n");

        Dictionary dict = new Dictionary();

        String[][] entries =
        {
                { "apple", "A popular fruit" },
                { "applet", "A type of Java program that runs in a browser, now obsolete" },
                { "app", "An application, usually for a mobile device" },
                { "ball", "A round object used in sports" },
                { "cat", "A popular low-maintenance pet" }
        };

        System.out.println("\nAdding entries:");
        for (String[] entry : entries)
        {
            boolean exists = dict.addEntry(entry[0], entry[1], false);
            System.out.println("Added " + entry[0] + " -> Exists? " + exists);
        }

        System.out.println("\nLooking up 'apple':");
        System.out.println(dict.lookup("apple", false));

        System.out.println("\nLooking up similar words for 'app':");
        Map<String, String> similarWords = dict.lookup("app", true);
        similarWords.forEach((word, definition) -> System.out.println(word + ": " + definition));

        System.out.println("\nPrinting all entries:");
        dict.printEntries();
    }
}
