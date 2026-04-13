import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ProductTest
{
    @Test
    void testConstructor()
    {
        Product p = new Product("10001", "Laptop", "Gaming", 1200.0);

        assertEquals("10001", p.getID());
        assertEquals("Laptop", p.getName());
        assertEquals("Gaming", p.getDescription());
        assertEquals(1200.0, p.getCost());
    }

    @Test
    void testOverloadedConstructor()
    {
        Product p = new Product("10001", "Laptop");

        assertEquals("10001", p.getID());
        assertEquals("Laptop", p.getName());
        assertEquals("", p.getDescription());
        assertEquals(0.0, p.getCost());
    }

    @Test
    void testSetters()
    {
        Product p = new Product("10001", "Laptop");

        p.setName("Phone");
        p.setDescription("Smartphone");
        p.setCost(800.0);

        assertEquals("Phone", p.getName());
        assertEquals("Smartphone", p.getDescription());
        assertEquals(800.0, p.getCost());
    }

    @Test
    void testToCSV()
    {
        Product p = new Product("10001", "Laptop", "Gaming", 1200.0);
        assertEquals("10001,Laptop,Gaming,1200.0", p.toCSV());
    }

    @Test
    void testToJSON()
    {
        Product p = new Product("10001", "Laptop", "Gaming", 1200.0);
        assertTrue(p.toJSON().contains("Laptop"));
    }

    @Test
    void testToXML()
    {
        Product p = new Product("10001", "Laptop", "Gaming", 1200.0);
        assertTrue(p.toXML().contains("Laptop"));
    }

    @Test
    void testEquals()
    {
        Product p1 = new Product("10001", "Laptop");
        Product p2 = new Product("10002", "Phone");

        assertFalse(p1.equals(p2));
    }
}