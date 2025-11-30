package lab11.company;
import lab11.customers.Customers;
import lab11.orders.IncomingOrder;
import lab11.orders.OutgoingOrder;
import lab11.suppliers.Suppliers;

public class Company
{
    private static final String COMPANY_VAT = "COMPANY-VAT-123";
    private Customers customers = new Customers();
    private Suppliers suppliers = new Suppliers();
    public void addPersonCustomer(String name, String email)
    {
        PersonCustomer customer = new PersonCustomer(name, email);
        customers.add(customer);
    }

    public void addOrganisationCustomer(String name, String email, String contactName, String vatNumber)
    {
        OrganisationCustomer customer = new OrganisationCustomer(name, email, contactName, vatNumber);
        customers.add(customer);
    }

    public void addOrganisationSupplier(String name, String email, String contactName)
    {
        OrganisationSupplier supplier = new OrganisationSupplier(name, email, contactName);
        suppliers.add(supplier);
    }

    public Customers getCustomers()
    {
        return customers;
    }

    public Suppliers getSuppliers()
    {
        return suppliers;
    }

    public String getVatNumber()
    {
        return COMPANY_VAT;
    }

    public static void main(String[] args)
    {
        Company company = new Company();

        company.addPersonCustomer("Joe Bloggs", "jb@gm.com");
        company.addPersonCustomer("Jane Cloggs", "jc@hy.ie");
        company.addOrganisationCustomer("Cards", "mm@cards.com", "Minnie Moggs", "CARDS-VAT-999");

        company.addOrganisationSupplier("WoodCo", "bb@wood.com", "Bobby Briggs");
        company.addOrganisationSupplier("Glue", "info@glue.com", "Maxie Maggs");

        IncomingOrder[] incomingOrders =
        {
            new IncomingOrder(1, "Card 100 10x15", 7),
            new IncomingOrder(2, "Card 100 10x15", 7),
            new IncomingOrder(3, "Card 1000 10x15", 50)
        };
        company.getCustomers().sendReceipts(incomingOrders);

        System.out.println("\n=== Sending Orders ===\n");

        OutgoingOrder[] outgoingOrders =
        {
            new OutgoingOrder(4, "Wood 1x3", 10),
            new OutgoingOrder(5, "Glue 5l", 2)
        };
        company.getSuppliers().sendOrders(outgoingOrders);
    }
}
