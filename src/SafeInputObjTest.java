import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SafeInputObjTest
{
    @Test
    void testConstructor()
    {
        SafeInputObj in = new SafeInputObj();
        assertNotNull(in);
    }
}