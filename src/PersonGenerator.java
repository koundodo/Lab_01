import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;


import static java.nio.file.StandardOpenOption.CREATE;

public class PersonGenerator
{
    public static void main(String[] args)
    {

        SafeInputObj in = new SafeInputObj();
        ArrayList<Person> people = new ArrayList<>();
        String fileName = in.getNonZeroLenString("Enter output file name (ex: PersonTestData.txt)");


        boolean isDone = false;


        do {

            String personID = in.getNonZeroLenString("Enter your ID?");
            String firstName = in.getNonZeroLenString("Enter your first name?");
            String lastName = in.getNonZeroLenString("Enter your last name?");
            String title = in.getNonZeroLenString("Enter your title [Mrs, Mr, Esq, Miss, etc..]? ");
            int yearOfBirth = in.getInt("Enter your birth year");


            Person p  = new Person(personID, firstName, lastName, title, yearOfBirth);
            people.add(p);

            System.out.println("Person " + p.formalName() + " is added");
            isDone = in.getYNConfirm("Are you done?");
        } while (!isDone);


        Path file = Paths.get(System.getProperty("user.dir") + "/src/" + fileName);

        try (BufferedWriter writer = Files.newBufferedWriter(file, CREATE))
        {
            for (Person p : people)
            {
                writer.write(p.toCSV());
                writer.newLine();
            }

            System.out.println("Data file written successfully!");
        }
        catch (IOException e)
        {
            e.printStackTrace();
        }

    }
}
