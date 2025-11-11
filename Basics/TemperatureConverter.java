import java.util.Scanner;

public class TemperatureConverter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("---- Temperature Conerter ----");
        System.out.println("1. Celcius to Fahrenheit");
        System.out.println("2.  Fahrenheit to Celsius");
        System.out.print("Enter choice 1 and 2 : ");
        int choice = sc.nextInt();

        double ConvertedTemp = 0;
        if(choice == 1) {
            System.out.print("Enter temperature in Celsius : ");
            double celsius = sc.nextDouble();
            ConvertedTemp = (celsius * 9/5) +32;
            System.out.print("Temperature in Fahrenheit : " + ConvertedTemp);
        } else if (choice == 2) {
            System.out.print("Enter temperature in Fahrenheit : ");
            double fahrenheit = sc.nextDouble();
            ConvertedTemp = (fahrenheit - 32) * 5/9;
            System.out.print("Temperature in Celsius : " + ConvertedTemp);
        } else {
            System.out.println("Invalid Choice");
        }

        sc.close();
    }
}
