import javax.swing.*;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;

public class ProductReader
{


    public static void main(String[] args)
    {

        JFileChooser chooser = new JFileChooser();
        chooser.setCurrentDirectory(new File(System.getProperty("user.dir")));
        String rec = "";

        ArrayList<Product> products = new ArrayList<>();

        final int FIELDS_LENGTH = 4;

        if(chooser.showOpenDialog(null) == JFileChooser.APPROVE_OPTION)

        {
            File selectedFile = chooser.getSelectedFile();
            Path file = selectedFile.toPath();

            try(BufferedReader reader = Files.newBufferedReader(file))
            {

                while((rec = reader.readLine()) != null)
                {
                    String[] fields = rec.split(",");
                    if(fields.length == FIELDS_LENGTH)
                    {
                        Product product = new Product(
                                fields[0].trim(),
                                fields[1].trim(),
                                fields[2].trim(),
                                Double.parseDouble(fields[3].trim())
                        );
                        products.add(product);
                    }
                    else
                    {
                        System.out.println("Found a record that is possibly corrupt: ");
                        System.out.println(rec);
                    }
                }
                System.out.println("\nData file read!");
                System.out.printf("\n%-8s%-25s%-25s%8s\n",
                        "ID", "Name", "Description", "Cost");
                System.out.println("==============================================");

                for(Product p : products)
                {
                    System.out.printf("\n%-8s%-25s%-25s%8.2f",
                    p.getID(),
                    p.getName(),
                    p.getDescription(),
                    p.getCost());
                }
            }
            catch(IOException e)
            {
                e.printStackTrace();
            }
        }
        else
        {
            System.out.println("Failed to choose a file to process");
            System.out.println("Run the program again!");
            System.exit(0);
        }
    }

}
