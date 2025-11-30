public class Main
{
    public static void main(String[] args)
    {
        String inputText = ConsoleReader.readInput();

        IDExtractor extractor = new IDExtractor(inputText);

        System.out.println("\nRaw ID's:");
        extractor.getIds().forEach(System.out::println);

        System.out.println("\nLocations and Numbers:");
        extractor.convertToLocations().forEach(System.out::println);

        System.out.println("\nFiltered IDs (City):");
        extractor.filterByLocation("city").forEach(System.out::println);
    }
}
