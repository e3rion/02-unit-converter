import java.util.Scanner;



public class UnitConverter {
    public static void main(String[] args) {


        int unitConverter;
        double baseUnit;
        double newUnit;

        Scanner scanner = new Scanner(System.in);


        while (true) {

            System.out.println("Welcome to the unit converter !\n");
            System.out.println("1. Celsius to Fahrenheit\n" +
                    "2. Fahrenheit to celsius\n" +
                    "3. KM to Miles\n" +
                    "4. Miles to KM\n" +
                    "5. KG to LBs\n" +
                    "6. LBs to KG\n" +
                    "7. Exit");

            do {
                System.out.println("Choose your converter below: ");
                if (scanner.hasNextInt()){
                    unitConverter = scanner.nextInt();
                    if (unitConverter < 1 || unitConverter > 7) {
                        System.out.println("Invalid option, try again.");
                    }
                    } else {
                    scanner.next();
                    System.out.println("That's not a number, try again !");
                    unitConverter = 0;
                }

            } while (unitConverter < 1 || unitConverter > 7);

            if (unitConverter == 7){
                break;
            }



            if (unitConverter == 1) {
                System.out.println("Enter the temperature in Celsius: ");
                baseUnit = readNumber(scanner);
                newUnit = celsiusToFahrenheit(baseUnit);
                System.out.printf("The temperature in Fahrenheit is: %.2f %n%n", newUnit);
            } else if (unitConverter == 2) {
                System.out.println("Enter the temperature in Fahrenheit: ");
                baseUnit = readNumber(scanner);
                newUnit = fahrenheitToCelsius(baseUnit);
                System.out.printf("The temperature in Celsius is: %.2f %n%n", newUnit);
            } else if (unitConverter == 3) {
                System.out.println("Enter the distance in KM: ");
                baseUnit = readNumber(scanner);
                newUnit = kmToMiles(baseUnit);
                System.out.printf("The distance in Miles is: %.2f %n%n", newUnit);
            } else if (unitConverter == 4) {
                System.out.println("Enter the distance in Miles: ");
                baseUnit = readNumber(scanner);
                newUnit = milesToKM(baseUnit);
                System.out.printf("The distance in KM is: %.2f %n%n", newUnit);
            } else if (unitConverter == 5) {
                System.out.println("Enter the weight in KG: ");
                baseUnit = readNumber(scanner);
                newUnit = kgToLBS(baseUnit);
                System.out.printf("The weight in LBs is: %.2f %n%n", newUnit);
            } else if (unitConverter == 6) {
                System.out.println("Enter the weight in LBs: ");
                baseUnit = readNumber(scanner);
                newUnit = lbsToKG(baseUnit);
                System.out.printf("The weight in KG is: %.2f %n%n", newUnit);
            }


        }

        scanner.close();

    }

    public static double celsiusToFahrenheit(double c){
        return (c * 1.8) + 32;
    }
    public static double fahrenheitToCelsius(double f){
        return (f - 32) / 1.8;
    }
    public static double kmToMiles(double k){
        return k * 0.621371;
    }
    public static double milesToKM(double l){
        return l / 0.621371;
    }
    public static double kgToLBS(double g){
        return g * 2.20462262;
    }
    public static double lbsToKG(double p){
        return p / 2.20462262;
    }
    public static double readNumber (Scanner scanner){
        while (!scanner.hasNextDouble()){
            scanner.next();
            System.out.println("That's not a number, try again !");
        }
        return scanner.nextDouble();
    }

}
