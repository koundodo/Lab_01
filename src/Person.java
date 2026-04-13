import java.util.Calendar;
public class Person
{
    private String ID;
    private String firstName;
    private String lastName;
    private String title;
    private int YOB;
    /**
     * Constructor that sets all fields of the person.
     * @param ID The ID of the person
     * @param firstName The first name of the person
     * @param lastName The last name of the person
     * @param title The title of the person
     * @param YOB The year of birth of the person
     */
    public Person(String ID, String firstName, String lastName, String title, int YOB)
    {
        this.ID = ID;
        this.firstName = firstName;
        this.lastName = lastName;
        this.title = title;

        if (YOB >= 1940 && YOB <=2010)
        {
        this.YOB = YOB;
        }
        else
        {
            this.YOB = 2000;
        }
    }
    /**
     * Overloaded constructor that sets only ID, first name, and last name.
     * @param ID The ID of the person
     * @param firstName The first name of the person
     * @param lastName The last name of the person
     */
    public Person (String ID, String firstName, String lastName)
    {
        this(ID, firstName, lastName, "", 2000);
    }
    /**
     * Gets the ID of the person.
     * @return The ID of the person
     */
    public String getID()
    {
        return ID;
    }
    /**
     * Gets the first name of the person.
     * @return The first name of the person
     */
    public String getFirstName() {
        return firstName;
    }
    /**
     * Sets the first name of the person.
     * @param firstName The new first name of the person
     */
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }
    /**
     * Gets the last name of the person.
     * @return The last name of the person
     */
    public String getLastName() {
        return lastName;
    }
    /**
     * Sets the last name of the person.
     * @param lastName The new last name of the person
     */
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }
    /**
     * Gets the title of the person.
     * @return The title of the person
     */
    public String getTitle() {
        return title;
    }
    /**
     * Sets the title of the person.
     * @param title The new title of the person
     */
    public void setTitle(String title) {
        this.title = title;
    }
    /**
     * Gets the year of birth of the person.
     * @return The year of birth of the person
     */
    public int getYOB() {
        return YOB;
    }
    /**
     * Sets the year of birth of the person if it is in the valid range.
     * @param YOB The new year of birth
     */
    public void setYOB(int YOB)
    {
        if (YOB >= 1940 && YOB <=2010)
        {
            this.YOB = YOB;
        }
    }
    /**
     * Returns the full name of the person.
     * @return first name + space + last name
     */
    public String fullName()
    {
        return firstName + " " + lastName;
    }
    /**
     * Returns the formal name of the person.
     * @return title + space + full name
     */
    public String formalName()
    {
        return title + " " + fullName();
    }
    /**
     * Calculates the person's age using the current year.
     * @return The age of the person as a string
     */
    public String getAge()
    {
        Calendar cal = Calendar.getInstance();
        int currentYear = cal.get(Calendar.YEAR);
        return String.valueOf(currentYear - YOB);
    }
    /**
     * Calculates the person's age for a specified year.
     * @param year The year used to calculate the age
     * @return The age of the person as a string
     */
    public String getAge(int year)
    {
        return String.valueOf(year - YOB);
    }
    /**
     * Converts the person object to a CSV formatted string.
     * @return A CSV string representing the person
     */
    public String toCSV()
    {
        return ID + "," + firstName + "," + lastName + "," + title + "," + YOB;
    }
    /**
     * Converts the person object to a JSON formatted string.
     * @return A JSON string representing the person
     */
    public String toJSON()
    {
        return "{\"ID\":\"" + ID + "\", \"firstName\":\"" + firstName + "\", \"lastName\":\"" + lastName + "\", \"title\":\"" + title + "\", \"YOB\":" + YOB + "}";
    }
    /**
     * Converts the person object to an XML formatted string.
     * @return An XML string representing the person
     */
    public String toXML()
    {
        return "<Person " +
                "ID='" + ID + "' " +
                "firstName='" + firstName + "' " +
                "lastName='" + lastName + "' " +
                "title='" + title + "' " +
                "YOB='" + YOB + "'" +
                " />";
    }
    /**
     * Returns a string representation of the person.
     * @return A string containing the person's details
     */
    @Override
    public String toString() {
        return "Person{" +
                "ID='" + ID + '\'' +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", title='" + title + '\'' +
                ", YOB=" + YOB +
                '}';
    }
    /**
     * Compares this person to another object for equality.
     * @param obj The object to compare to
     * @return true if both persons have the same ID, false otherwise
     */
    @Override
    public boolean equals(Object obj)
    {
        if (this == obj)
        {
            return true;
        }
        if (obj == null || getClass() != obj.getClass())
        {
            return false;
        }
    Person other = (Person) obj;
    return ID.equals(other.ID);
    }
}
