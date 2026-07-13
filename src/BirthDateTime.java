import java.util.Scanner;

public class BirthDateTime
{
    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);
        int year = 0;
        int month = 0;
        int day = 0;
        int hour = 0;
        int minute = 0;
        int maxDay = 31;

        year = SafeInput.getRangedInt(in, "Enter the birth year", 1950, 2015);
        month = SafeInput.getRangedInt(in, "Enter the birth month", 1, 12);

        switch (month)
        {
            case 1:
            case 3:
            case 5:
            case 7:
            case 8:
            case 10:
            case 12:
                maxDay = 31;
                break;
            case 4:
            case 6:
            case 9:
            case 11:
                maxDay = 30;
                break;
            case 2:
                maxDay = 29;
                break;
        }

        day = SafeInput.getRangedInt(in, "Enter the birth day", 1, maxDay);
        hour = SafeInput.getRangedInt(in, "Enter the birth hour", 1, 24);
        minute = SafeInput.getRangedInt(in, "Enter the birth minute", 1, 59);

        System.out.println("\nDate and Time of Birth: " + month + "/" + day + "/" + year + " " + hour + ":" + minute);
    }
}