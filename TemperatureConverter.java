import java.util.Scanner;

public class TemperatureConverter {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Temperature Converter");

        System.out.print("Enter temperature value: ");
        double temp = sc.nextDouble();

        System.out.println("Choose current scale:");
        System.out.println("1. Celsius");
        System.out.println("2. Fahrenheit");
        System.out.println("3. Kelvin");

        int from = sc.nextInt();

        System.out.println("Convert to:");
        System.out.println("1. Celsius");
        System.out.println("2. Fahrenheit");
        System.out.println("3. Kelvin");

        int to = sc.nextInt();

        double result = 0;

        if (from == 1 && to == 2) {
            result = (temp * 9 / 5) + 32;
            System.out.println("Converted Temperature: " + result + " °F");
        }

        else if (from == 1 && to == 3) {
            result = temp + 273.15;
            System.out.println("Converted Temperature: " + result + " K");
        }

        else if (from == 2 && to == 1) {
            result = (temp - 32) * 5 / 9;
            System.out.println("Converted Temperature: " + result + " °C");
        }

        else if (from == 2 && to == 3) {
            result = ((temp - 32) * 5 / 9) + 273.15;
            System.out.println("Converted Temperature: " + result + " K");
        }

        else if (from == 3 && to == 1) {
            result = temp - 273.15;
            System.out.println("Converted Temperature: " + result + " °C");
        }

        else if (from == 3 && to == 2) {
            result = ((temp - 273.15) * 9 / 5) + 32;
            System.out.println("Converted Temperature: " + result + " °F");
        }

        else if (from == to) {
            System.out.println("Same scale entered. Temperature: " + temp);
        }

        else {
            System.out.println("Invalid Input");
        }

        sc.close();
    }
}