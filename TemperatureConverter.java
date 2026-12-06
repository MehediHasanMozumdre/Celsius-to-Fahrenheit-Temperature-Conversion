import java.util.Scanner;

public class TemperatureConverter {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        double c, f;

        System.out.print("Enter Celsius temperature: ");
        c = input.nextDouble();

        f = (c * 1.8) + 32;

        System.out.println("Fahrenheit: " + f);

        input.close();
    }
}

