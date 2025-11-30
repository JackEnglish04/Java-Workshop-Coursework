public class Catalogue
{
    private FoodProduct[] foodProducts;
    private ClothingProduct[] clothingProducts;

    public Catalogue(FoodProduct[] foodProducts, ClothingProduct[] clothingProducts)
    {
        this.foodProducts = foodProducts;
        this.clothingProducts = clothingProducts;
    }

    public Product getProductByName(String name)
    {
        for (FoodProduct food : foodProducts)
        {
            if (food != null && food.getName().equals(name))
            {
                return food;
            }
        }
        for (ClothingProduct clothing : clothingProducts)
        {
            if (clothing != null && clothing.getName().equals(name))
            {
                return clothing;
            }
        }
        return null;
    }
}
