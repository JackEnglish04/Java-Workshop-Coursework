import java.util.Scanner;

public class ConsoleReader
{
    public static String readInput()
    {
        Scanner scanner = new Scanner(System.in);
        StringBuilder inputBuilder = new StringBuilder();

        System.out.println("\nPlease enter some codes in the format (letter)00(6 numbers).\nThen, write [END] on a new line to finish:");
        while (scanner.hasNextLine())
        {
            String line = scanner.nextLine();
            if (line.equals("[END]"))
            {
                break;
            }
            inputBuilder.append(line).append("\n");
        }

        scanner.close();
        return inputBuilder.toString();
    }
}
