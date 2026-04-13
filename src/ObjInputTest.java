public class ObjInputTest
{
    public static void main (String[] args)
    {
        SafeInputObj in = new SafeInputObj();

        String firstName;
        int age;
        int favNum;
        double price;
        double gpa;
        boolean done;
        String code;

        firstName = in.getNonZeroLenString("Enter your name");
        age = in.getInt("Enter your age");
        favNum = in.getRangedInt("Enter a number",1,10);
        price = in.getDouble("Enter a price");
        gpa = in.getRangedDouble("Enter your gpa",0.00, 5.0);
        code = in.getRegExString("Enter a code of three letters", "[A-Za-z]{3}");

        done = in.getYNConfirm("Are you done?");
        System.out.println("\nYou entered:");
        System.out.println("Name: " + firstName);
        System.out.println("Age: " + age);
        System.out.println("Favorite number: " + favNum);
        System.out.println("Price: " + price);
        System.out.println("Your gpa: " + gpa);
        System.out.println("Done: " + done);
        System.out.println("Your code: " + code);

    }
}
