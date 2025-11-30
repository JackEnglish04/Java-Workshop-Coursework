import java.util.ArrayList;

public class Shop
{
    private ArrayList<Product> products;

    // Constructor for the initial data
    public Shop()
    {
        products = new ArrayList<>();
        loadInitialData();
    }

    private void loadInitialData()
    {
        addProduct("milk", "Used for baking and drinking", 10);
        addProduct("bread", "Used for food", 4);
        addProduct("tea", "Used for drinking", 1);
        addProduct("eggs", "Used for cooking and eating", 33);
        addProduct("ice cream", "Used for desert (honeycomb flavour)", 2);
    }

    // Add a product
    public void addProduct(String name, String description, int stock)
    {
        products.add(new Product(name, description, stock));
    }

    // Remove a product
    public void removeProduct(String name)
    {
        products.removeIf(product -> product.getName().equalsIgnoreCase(name));
    }

    // Restock a product
    public void restockProduct(String name, int amount)
    {
        for (Product product : products)
        {
            if (product.getName().equalsIgnoreCase(name))
            {
                product.restock(amount);
                return;
            }
        }
    }

    // Sell a product
    public boolean sellProduct(String name, int amount)
    {
        for (Product product : products)
        {
            if (product.getName().equalsIgnoreCase(name))
            {
                return product.sell(amount);
            }
        }
        return false;
    }

    // Print product list
    public void printProductList()
    {
        for (Product product : products)
        {
            System.out.println(product);
        }
    }
}
