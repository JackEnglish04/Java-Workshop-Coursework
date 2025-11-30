package lab11.company;

public class Person extends InvolvedParty
{
    protected String dateOfBirth;

    public Person(String name, String email, String dateOfBirth)
    {
        super(name, email);
        this.dateOfBirth = dateOfBirth;
    }
}

