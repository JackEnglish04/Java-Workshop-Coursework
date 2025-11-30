public class Product
{
    private static int lastID = 0;
    private String name;
    private String description;
    private float RRP;
    private int catalogueID;

    public Product(String... args)
    {
        this.catalogueID = generateUniqueID();

        if (args.length > 0) this.name = args[0];
        if (args.length > 1) this.description = args[1];
        if (args.length > 2)
        {
            try
            {
                this.RRP = Float.parseFloat(args[2]);
            }
            catch (NumberFormatException e)
            {
                this.RRP = 0.0f;
            }
        }
    }

    private static int generateUniqueID()
    {
        return ++lastID;
    }

    public String getName()
    {
        return name;
    }

    public String getDescription()
    {
        return description;
    }

    public float getRRP()
    {
        return RRP;
    }

    public int getCatalogueID()
    {
        return catalogueID;
    }
}

class FoodProduct extends Product
{
    private String timeToExpiry;

    public FoodProduct(String... args)
    {
        super(args);
        if (args.length > 3)
        {
            this.timeToExpiry = args[3];
        }
    }

    public String getTimeToExpiry()
    {
        return timeToExpiry;
    }
}

class ClothingProduct extends Product
{
    private int washTemperature;

    public ClothingProduct(String... args)
    {
        super(args);
        if (args.length > 3)
        {
            try
            {
                this.washTemperature = Integer.parseInt(args[3]);
            }
            catch (NumberFormatException e)
            {
                this.washTemperature = 30;
            }
        }
    }

    public int getWashTemperature()
    {
        return washTemperature;
    }
}
