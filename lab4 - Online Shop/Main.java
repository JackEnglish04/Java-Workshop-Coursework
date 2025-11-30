public class Main
{
    public static void main(String[] args)
    {
        FoodProduct food1 = new FoodProduct("Apple", "Fresh Red Apple", "1.5", "7 Days");
        FoodProduct food2 = new FoodProduct("Banana", "Yellow Banana", "0.5", "5 Days");
        FoodProduct food3 = new FoodProduct("Orange", "Juicy Orange", "2.0", "10 Days");

        ClothingProduct clothing1 = new ClothingProduct("T-Shirt", "Cotton T-shirt", "15.99", "30");
        ClothingProduct clothing2 = new ClothingProduct("Jeans", "Blue Denim Jeans", "49.99", "40");
        ClothingProduct clothing3 = new ClothingProduct("Jacket", "Winter Jacket", "99.99", "60");

        FoodProduct[] foodArray = {food1, food2, food3};
        ClothingProduct[] clothingArray = {clothing1, clothing2, clothing3};
        Catalogue catalogue = new Catalogue(foodArray, clothingArray);

        Shop shop = new Shop();

        Product product1 = catalogue.getProductByName("Apple");
        Product product2 = catalogue.getProductByName("Banana");
        Product product3 = catalogue.getProductByName("T-Shirt");
        Product product4 = catalogue.getProductByName("Jeans");

        shop.addProduct(product1, 10);
        shop.addProduct(product2, 15);
        shop.addProduct(product3, 5);
        shop.addProduct(product4, 8);

        System.out.println("Current Value of Shop: " + shop.currentValue());

        shop.printProducts("food");

        shop.printProducts("clothing");
    }
}
