package lab11.company;
public abstract class InvolvedParty
{
    private static int nextId = 1;
    protected int id;
    protected String name;
    protected String email;
    public InvolvedParty(String name, String email)
    {
        this.id = nextId++;
        this.name = name;
        this.email = email;
    }

    public int getId()
    {
        return id;
    }
}
