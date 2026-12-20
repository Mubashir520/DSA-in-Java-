import java.util.Scanner;

public class SIUnitConverter {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice;
        double value, result;

        do {
            System.out.println("\n===== SI UNIT CONVERTER =====");
            System.out.println("1. Feet to Inch");
            System.out.println("2. Inch to Feet");
            System.out.println("3. Inch to Centimeter");
            System.out.println("4. Centimeter to Inch");
            System.out.println("5. Meter to Kilometer");
            System.out.println("6. Kilometer to Meter");
            System.out.println("7. Meter to Centimeter");
            System.out.println("8. Centimeter to Meter");
            System.out.println("9. Kilogram to Gram");
            System.out.println("10. Gram to Kilogram");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            
            choice = sc.nextInt();

            if (choice == 0) {
                System.out.println("Exiting program...");
                break;
            }

            System.out.print("Enter value: ");
            value = sc.nextDouble();

            switch (choice) {

                case 1:
                    result = value * 12;
                    System.out.println("Result: " + result + " inches");
                    break;

                case 2:
                    result = value / 12;
                    System.out.println("Result: " + result + " feet");
                    break;

                case 3:
                    result = value * 2.54;
                    System.out.println("Result: " + result + " cm");
                    break;

                case 4:
                    result = value / 2.54;
                    System.out.println("Result: " + result + " inches");
                    break;

                case 5:
                    result = value / 1000;
                    System.out.println("Result: " + result + " km");
                    break;

                case 6:
                    result = value * 1000;
                    System.out.println("Result: " + result + " meters");
                    break;

                case 7:
                    result = value * 100;
                    System.out.println("Result: " + result + " cm");
                    break;

                case 8:
                    result = value / 100;
                    System.out.println("Result: " + result + " meters");
                    break;

                case 9:
                    result = value * 1000;
                    System.out.println("Result: " + result + " grams");
                    break;

                case 10:
                    result = value / 1000;
                    System.out.println("Result: " + result + " kg");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (true);

        sc.close();
    }
}