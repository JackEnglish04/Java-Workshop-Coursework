interface Asset
{
    double currentValue();
}

class StoredProduct
{
    private Product product;
    private int stock;
    private float price;

    public StoredProduct(Product product, int stock)
    {
        this.product = product;
        this.stock = stock;
        this.price = product.getRRP();
    }

    public Product getProduct()
    {
        return product;
    }

    public int getStock()
    {
        return stock;
    }

    public float getPrice()
    {
        return price;
    }

    public float totalValue()
    {
        return stock * price;
    }
}

class Shop implements Asset
{
    private StoredProduct[] storedProducts = new StoredProduct[5];

    public void addProduct(Product p, int amount)
    {
        for (int i = 0; i < storedProducts.length; i++)
        {
            if (storedProducts[i] == null)
            {
                storedProducts[i] = new StoredProduct(p, amount);
                return;
            }
        }

        StoredProduct[] newArray = new StoredProduct[storedProducts.length * 2];
        System.arraycopy(storedProducts, 0, newArray, 0, storedProducts.length);
        storedProducts = newArray;
        storedProducts[storedProducts.length / 2] = new StoredProduct(p, amount);
    }

    public void printProducts(String type)
    {
        switch (type.toLowerCase())
        {
            case "food":
                for (StoredProduct storedProduct : storedProducts)
                {
                    if (storedProduct != null && storedProduct.getProduct() instanceof FoodProduct)
                    {
                        System.out.println("Food Product: " + storedProduct.getProduct().getName() + ", Description: " + storedProduct.getProduct().getDescription() + ", RRP: " + storedProduct.getProduct().getRRP() + ", Stock: " + storedProduct.getStock() + ", Price: " + storedProduct.getPrice());
                    }
                }
                break;
            case "clothing":
                for (StoredProduct storedProduct : storedProducts)
                {
                    if (storedProduct != null && storedProduct.getProduct() instanceof ClothingProduct)
                    {
                        System.out.println("Clothing Product: " + storedProduct.getProduct().getName() + ", Description: " + storedProduct.getProduct().getDescription() + ", RRP: " + storedProduct.getProduct().getRRP() + ", Stock: " + storedProduct.getStock() + ", Price: " + storedProduct.getPrice());
                    }
                }
                break;
            default:
                System.out.println("Invalid product type! Use 'food' or 'clothing'.");
        }
    }

    @Override
    public double currentValue()
    {
        double totalValue = 0;
        for (StoredProduct storedProduct : storedProducts)
        {
            if (storedProduct != null)
            {
                totalValue += storedProduct.totalValue();
            }
        }
        return totalValue;
    }
}

