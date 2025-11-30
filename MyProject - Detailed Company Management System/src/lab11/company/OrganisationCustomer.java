package lab11.company;
import lab11.customers.Customer;
import lab11.emails.EmailSystem;

public class OrganisationCustomer extends Organisation implements Customer
{
    private String vatNumber;

    public OrganisationCustomer(String name, String email, String contactName, String vatNumber)
    {
        super(name, email, contactName);
        this.vatNumber = vatNumber;
    }

    @Override
    public void sendReceipt(String item, int price)
    {
        double priceExVat = price * 0.8;
        double vat = price * 0.2;
        String subject = "VAT Receipt";
        String body = "VAT Number: " + vatNumber + "\nItem: " + item + "\nPrice (excl. VAT): $" + String.format("%.2f", priceExVat) + "\nVAT: $" + String.format("%.2f", vat);
        EmailSystem.sendEmail(email, subject, body);
    }

    @Override
    public int getId()
    {
        return id;
    }
}

