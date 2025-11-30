package lab11.company;
import lab11.emails.EmailSystem;
import lab11.suppliers.Supplier;

public class OrganisationSupplier extends Organisation implements Supplier
{
    public OrganisationSupplier(String name, String email, String contactName)
    {
        super(name, email, contactName);
    }

    @Override
    public void sendOrder(String item, int quantity)
    {
        String subject = "Purchase Order";
        String body = "To: " + contactName + "\nItem: " + item + "\nQuantity: " + quantity;
        EmailSystem.sendEmail(email, subject, body);
    }

    @Override
    public int getId()
    {
        return id;
    }
}
