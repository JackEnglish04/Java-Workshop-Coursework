import java.io.*;
import java.nio.file.*;
import java.util.*;
import java.util.stream.*;

class ProductList
{
    private final List<Product> products;

    public ProductList(String fileName)
    {
        try (Stream<String> lines = Files.lines(Path.of(fileName)))
        {
            products = lines.skip(1).map(this::parseProduct).filter(Objects::nonNull).collect(Collectors.toList());
        }
        catch (IOException e)
        {
            throw new RuntimeException("Error reading file: " + fileName, e);
        }
    }

    private Product parseProduct(String line)
    {
        try
        {
            String[] fields = line.split(",");
            int id = parseId(fields[0].trim());
            String name = fields[1].trim();
            String category = fields[2].trim();
            String subCategory = fields[3].trim();
            double price = parsePrice(fields[4].trim(), id);
            return new Product(id, name, category, subCategory, price);
        }
        catch (Exception e)
        {
            System.err.println("Error processing line: " + line + " | " + e.getMessage());
            return null;
        }
    }

    private int parseId(String idStr)
    {
        try
        {
            return Integer.parseInt(idStr);
        }
        catch (NumberFormatException e)
        {
            return -1;
        }
    }

    private double parsePrice(String priceStr, int id)
    {
        try
        {
            return Double.parseDouble(priceStr);
        }
        catch (NumberFormatException e)
        {
            throw new IllegalArgumentException("Invalid price for product ID " + id);
        }
    }

    public List<Product> getProducts()
    {
        return new ArrayList<>(products);
    }
}
