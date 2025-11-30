package lab11.company;
import lab11.customers.Customer;
import lab11.emails.EmailSystem;

public class PersonCustomer extends Person implements Customer
{
    public PersonCustomer(String name, String email)
    {
        super(name, email, "");
    }

    @Override
    public void sendReceipt(String item, int price)
    {
        String subject = "Your Receipt";
        String body = "Item: " + item + "\nTotal Price: $" + price;
        EmailSystem.sendEmail(email, subject, body);
    }

    @Override
    public int getId()
    {
        return id;
    }
}
