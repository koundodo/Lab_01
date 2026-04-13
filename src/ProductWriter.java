import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;


public class ProductWriter
{
    public static void main(String[] args)
    {
        SafeInputObj in = new SafeInputObj();
        ArrayList<Product> recs = new ArrayList<>();

        String fileName = in.getNonZeroLenString("Enter output file name (ex: ProductTestData.txt)");

        boolean isDone = false;

        do
        {
            String productID = in.getNonZeroLenString("Enter product ID:");
            String name = in.getNonZeroLenString("Enter the name of your product?");
            String description = in.getNonZeroLenString("Enter product description");
            double cost = in.getDouble("Enter price of your product?");

            // make sure this order matches your Product constructor
            Product product = new Product(productID, name, description, cost);

            recs.add(product);

            System.out.println(product.toString());

            isDone = in.getYNConfirm("Are you done?");

        } while(!isDone);

        Path file = Paths.get(System.getProperty("user.dir"), "src", fileName);

        try (BufferedWriter writer = Files.newBufferedWriter(file))
        {
            for(Product p : recs)
            {
                writer.write(p.toCSV());
                writer.newLine();
            }

            System.out.println("Data file written!");
        }
        catch (IOException e)
        {
            e.printStackTrace();
        }

    }
}