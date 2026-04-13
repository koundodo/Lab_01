import javax.swing.*;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;

public class PersonReader
{
    public static void main(String[] args)
    {

        JFileChooser chooser = new JFileChooser();
        ArrayList<Person> people = new ArrayList<>();

        chooser.setCurrentDirectory(new File(System.getProperty("user.dir")));

        if (chooser.showOpenDialog(null) == JFileChooser.APPROVE_OPTION)
        {
            File selectedFile = chooser.getSelectedFile();
            Path file = selectedFile.toPath();
            try(BufferedReader reader = Files.newBufferedReader(file))
            {
                String line;
                while ((line = reader.readLine()) != null)
                {
                    String[] fields = line.split(",");
                    if (fields.length == 5)
                    {
                        Person p = new Person
                          (
                             fields[0].trim(),
                             fields[2].trim(),
                             fields[2].trim(),
                             fields[3].trim(),
                             Integer.parseInt(fields[4].trim())
                          );
                        people.add(p);
                    }
                    else
                    {
                        System.out.println("Corrupt record: " + line);
                    }
                }
            }
            catch(IOException e)
            {
                e.printStackTrace();
            }
            System.out.printf("%-8s %-15s %-15s %-10s %-6s\n",
                    "ID", "First", "Last", "Title", "YOB");
            System.out.println("==============================================");

            for(Person p: people)
            {
                System.out.printf("%-8s %-15s %-15s %-10s %-6d\n", p.getID(), p.getFirstName(), p.getLastName(), p.getTitle(), p.getYOB());
            }

        }
        else
        {
            System.out.println("No file selected :( ");
        }

    }
}
