public class CtoFTableDisplay
{
    public static void main(String[] args)
    {
        double celsius = 0.0;
        double fahrenheit = 0.0;

        System.out.printf("%-15s%-15s%n", "Celsius", "Fahrenheit");

        for (celsius = -100; celsius <= 100; celsius++)
        {
            fahrenheit = CtoF(celsius);
            System.out.printf("%-15.1f%-15.1f%n", celsius, fahrenheit);
        }
    }

    public static double CtoF(double Celsius)
    {
        double fahrenheit = 0.0;
        fahrenheit = (Celsius * 9.0 / 5.0) + 32;
        return fahrenheit;
    }
}