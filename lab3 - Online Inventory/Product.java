public class Product
{
    private String name;
    private String description;
    private int stock;

    // Constructor
    public Product(String name, String description, int stock)
    {
        this.name = name;
        this.description = description;
        this.stock = stock;
    }

    // Get variables, which get stuff
    public String getName() { return name; }
    public String getDescription() { return description; }
    public int getStock() { return stock; }

    // Stock Management
    public void restock(int amount)
    {
        if (amount > 0) {
            stock += amount;
        }
    }

    public boolean sell(int amount)
    {
        if (amount > 0 && stock >= amount)
            {
            stock -= amount;
            return true;
        }
        return false;  // Not enough stock
    }

    // Print Product Info
    @Override
    public String toString()
    {
        return name + " - " + description + " (Stock: " + stock + ")";
    }
}
