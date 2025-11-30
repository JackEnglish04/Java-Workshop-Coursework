// Online shop java code

public class Main
{
    public static void main(String[] args)
    {
        Shop shop = new Shop();
        
        System.out.println("\nProduct List:\n");
        shop.printProductList();

        // Test adding a new product to list
        System.out.println("\nAdding 'coffee'...");
        shop.addProduct("coffee", "Ground coffee beans", 5);
        shop.printProductList();

        // Test selling a product
        System.out.println("\nSelling 2 eggs...");
        if (shop.sellProduct("eggs", 2))
        {
            System.out.println("Eggs sold successfully.");
        }
        else
        {
            System.out.println("Not enough eggs in stock.");
        }

        shop.printProductList();

        // Test restocking
        System.out.println("\nRestocking milk with 5 more units...");
        shop.restockProduct("milk", 5);
        shop.printProductList();

        // Test removing a product
        System.out.println("\nRemoving 'tea'...");
        shop.removeProduct("tea");
        shop.printProductList();
    }
}
