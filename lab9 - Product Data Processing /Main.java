import java.io.*;
import java.util.*;
import java.util.stream.*;

public class Main
{
    private static final double EURO_TO_DOLLAR = 1.1;
    public static void main(String[] args)
    {
        String inputFile = "products.txt";
        String outputFile = "products_converted.csv";
        ProductList productList = new ProductList(inputFile);

        try (PrintWriter writer = new PrintWriter(new FileWriter(outputFile)))
        {
            writer.println("ID,Name,Category,SubCategory,Price ($)");
            productList.getProducts().stream().map(p -> new Product(p.id(), p.name(), p.category(), p.subCategory(), p.price() * EURO_TO_DOLLAR)).map(p -> String.join(",", String.valueOf(p.id()), p.name(), p.category(), p.subCategory(), String.format("%.2f", p.price()))).forEach(writer::println);
        }
        catch (IOException e)
        {
            System.err.println("Error writing CSV file: " + e.getMessage());
        }

        Map<String, Double> avgPricesByCategory = productList.getProducts().stream().collect(Collectors.groupingBy(Product::category, Collectors.averagingDouble(Product::price)));
        avgPricesByCategory.entrySet().stream().sorted(Map.Entry.comparingByValue(Comparator.reverseOrder())).forEach(entry -> System.out.println(entry.getKey() + ": $" + String.format("%.2f", entry.getValue())));
    }
}
