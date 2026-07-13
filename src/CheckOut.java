import java.util.Scanner;

public class CheckOut
{
    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);
        double price = 0.0;
        double total = 0.0;
        boolean more = true;

        do
        {
            price = SafeInput.getRangedDouble(in, "Enter the price of the item", 0.50, 10.00);
            total += price;
            more = SafeInput.getYNConfirm(in, "Do you have another item");
        } while (more);

        System.out.printf("\nYour total cost is: $%.2f%n", total);
    }
}