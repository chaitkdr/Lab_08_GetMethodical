import java.util.Scanner;

public class Reggie
{
    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);
        String ssn = "";
        String mNumber = "";
        String menuChoice = "";

        ssn = SafeInput.getRegExString(in, "Enter your SSN (xxx-xx-xxxx)", "^\\d{3}-\\d{2}-\\d{4}$");
        mNumber = SafeInput.getRegExString(in, "Enter your UC M Number (Mxxxxx)", "^(M|m)\\d{5}$");
        menuChoice = SafeInput.getRegExString(in, "Enter a menu choice (O, S, V, Q)", "^[OoSsVvQq]$");

        System.out.println("\nSSN entered: " + ssn);
        System.out.println("M Number entered: " + mNumber);
        System.out.println("Menu choice entered: " + menuChoice);
    }
}